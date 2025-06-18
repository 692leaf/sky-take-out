package com.sky.utils;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * Http工具类：封装了使用 Apache HttpClient 发送 GET、POST 表单和 POST JSON 请求的方法。
 */
@Slf4j
public class HttpClientUtil {

    // 定义请求超时时间（单位：毫秒）
    static final int TIMEOUT_MSEC = 5 * 1000;

    /**
     * 发送GET方式请求
     *
     * @param url      请求地址
     * @param paramMap 请求参数（Map格式）
     * @return 响应结果字符串
     */
    public static String doGet(String url, Map<String, String> paramMap) {
        // 创建一个默认的 HttpClient 实例
        CloseableHttpClient httpClient = HttpClients.createDefault();

        // 初始化响应结果字符串
        String result = "";
        // 声明响应对象
        CloseableHttpResponse response = null;

        try {
            // 使用 URIBuilder 构建带参数的 URI
            URIBuilder builder = new URIBuilder(url);
            if (paramMap != null) {
                // 遍历参数并添加到 URI 查询字符串中
                for (String key : paramMap.keySet()) {
                    builder.addParameter(key, paramMap.get(key));
                }
            }
            // 构建最终的 URI 对象
            URI uri = builder.build();


            log.info("构建最终的 URI 对象： " + uri.toString());

            // 创建 GET 请求对象
            HttpGet httpGet = new HttpGet(uri);

            // 执行请求并获取响应
            response = httpClient.execute(httpGet);

            // 判断响应状态码是否为 200（成功）
            if (response.getStatusLine().getStatusCode() == 200) {
                // 将响应实体内容转换为字符串（使用 UTF-8 编码）

                System.out.println(response.getEntity() + "=============================");
                result = EntityUtils.toString(response.getEntity(), "UTF-8");
            }
        } catch (Exception e) {
            // 捕获异常并打印堆栈信息
            e.printStackTrace();
        } finally {
            try {
                // 关闭响应流
                if (response != null) {
                    response.close();
                }
                // 关闭客户端连接
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    /**
     * 发送POST表单方式请求（application/x-www-form-urlencoded）
     *
     * @param url      请求地址
     * @param paramMap 请求参数（Map格式）
     * @return 响应结果字符串
     * @throws IOException 抛出 IO 异常
     */
    public static String doPost(String url, Map<String, String> paramMap) throws IOException {
        // 创建 HttpClient 实例
        CloseableHttpClient httpClient = HttpClients.createDefault();
        // 声明响应对象
        CloseableHttpResponse response = null;
        // 初始化响应结果字符串
        String resultString = "";

        try {
            // 创建 POST 请求对象
            HttpPost httpPost = new HttpPost(url);

            // 如果参数不为空，则构造表单数据
            if (paramMap != null && !paramMap.isEmpty()) {
                // 创建参数列表
                List<NameValuePair> paramList = new ArrayList<>();
                // 遍历参数并加入列表
                for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                    paramList.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
                }
                // 创建表单实体对象，并指定编码为 UTF-8
                UrlEncodedFormEntity entity = new UrlEncodedFormEntity(paramList, "UTF-8");
                // 设置请求体
                httpPost.setEntity(entity);
            }

            // 设置请求配置（包括超时设置）
            httpPost.setConfig(builderRequestConfig());

            // 执行请求
            response = httpClient.execute(httpPost);

            // 获取响应状态码
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new IOException("HTTP 请求失败，状态码：" + statusCode);
            }

            // 获取响应实体
            HttpEntity entity = response.getEntity();
            if (entity == null) {
                throw new IOException("微信服务器返回空响应，请检查网络、code 是否有效、appid/secret 是否正确");
            }

            // 将响应实体转为字符串
            resultString = EntityUtils.toString(entity, "UTF-8");

            // 打印原始响应结果（调试用）
            System.out.println("【微信返回原始结果】：" + resultString);

            // 尝试将结果解析为 JSON 对象
            JSONObject jsonObject;
            try {
                jsonObject = JSONObject.parseObject(resultString);
            } catch (Exception e) {
                throw new IOException("返回结果不是合法的 JSON 格式：" + resultString);
            }

            // 获取错误码字段
            int errcode = jsonObject.getIntValue("errcode");
            if (errcode != 0) {
                String errmsg = jsonObject.getString("errmsg");
                throw new IOException("微信接口调用失败，错误码：" + errcode + "，信息：" + errmsg);
            }

        } finally {
            try {
                // 关闭响应流
                if (response != null) {
                    response.close();
                }
                // 关闭客户端连接
                if (httpClient != null) {
                    httpClient.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return resultString;
    }

    /**
     * 发送POST JSON方式请求（application/json）
     *
     * @param url      请求地址
     * @param paramMap 请求参数（Map格式）
     * @return 响应结果字符串
     * @throws IOException 抛出 IO 异常
     */
    public static String doPost4Json(String url, Map<String, String> paramMap) throws IOException {
        // 创建 HttpClient 实例
        CloseableHttpClient httpClient = HttpClients.createDefault();
        // 声明响应对象
        CloseableHttpResponse response = null;
        // 初始化响应结果字符串
        String resultString = "";

        try {
            // 创建 POST 请求对象
            HttpPost httpPost = new HttpPost(url);

            if (paramMap != null) {
                // 构造 JSON 格式的请求体
                JSONObject jsonObject = new JSONObject();
                for (Map.Entry<String, String> param : paramMap.entrySet()) {
                    jsonObject.put(param.getKey(), param.getValue());
                }

                // 将 JSON 字符串封装为 StringEntity
                StringEntity entity = new StringEntity(jsonObject.toString(), "utf-8");
                // 设置编码格式
                entity.setContentEncoding("utf-8");
                // 设置 Content-Type 为 application/json
                entity.setContentType("application/json");
                // 设置请求体
                httpPost.setEntity(entity);
            }

            // 设置请求配置（包括超时设置）
            httpPost.setConfig(builderRequestConfig());

            // 执行请求
            response = httpClient.execute(httpPost);

            // 获取响应内容并转换为字符串
            resultString = EntityUtils.toString(response.getEntity(), "UTF-8");
        } catch (Exception e) {
            // 捕获异常并抛出
            throw e;
        } finally {
            try {
                // 关闭响应流
                response.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return resultString;
    }

    /**
     * 构建请求配置对象（设置连接、请求、Socket 超时时间）
     *
     * @return RequestConfig 请求配置对象
     */
    private static RequestConfig builderRequestConfig() {
        return RequestConfig.custom()
                .setConnectTimeout(TIMEOUT_MSEC)         // 连接超时时间
                .setConnectionRequestTimeout(TIMEOUT_MSEC) // 从连接池获取连接的超时时间
                .setSocketTimeout(TIMEOUT_MSEC)           // Socket 数据传输超时时间
                .build();                                 // 构建配置对象
    }


}