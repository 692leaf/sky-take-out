package com.sky.Utils;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.sky.config.BaiduConfiguration;
import com.sky.constant.BaiduConstant;
import com.sky.entity.LatLng;
import com.sky.exception.BaiduException;
import com.sky.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class BaiduUtil {

    @Autowired
    private BaiduConfiguration baiduConfiguration;


    public LatLng getLatitudeAndLongitude(String address) {

        Map<String, String> map = new HashMap<>();
        map.put(BaiduConstant.ADDRESS, address);
        map.put(BaiduConstant.AK, baiduConfiguration.getAk());
        map.put(BaiduConstant.OUTPUT, BaiduConstant.OUTPUT_JSON); // 关键！指定返回 JSON 格式



        String position = HttpClientUtil.doGet(BaiduConstant.GEOCODING_URL, map);

        if (!StringUtils.isNotBlank(position)) {
            throw new BaiduException(BaiduConstant.GEOCODING_FAILED);
        }


        JSONObject jsonObject = JSON.parseObject(position);
        Integer status = jsonObject.getIntValue(BaiduConstant.STATUS);
        if (status != 0) {
            throw new BaiduException(BaiduConstant.GEOCODING_FAILED);
        }

        JSONObject jo1 = jsonObject.getJSONObject(BaiduConstant.RESULT).getJSONObject(BaiduConstant.LOCATION);
        Float fl1 = jo1.getFloat(BaiduConstant.LNG);    //经度
        Float fl2 = jo1.getFloat(BaiduConstant.LAT);    //纬度
        LatLng build = LatLng.builder()
                .lng(fl1.doubleValue())
                .lat(fl2.doubleValue())
                .build();

        log.info(BaiduConstant.COORDINATE+build.toString());
        return build;

    }


    /**
     * 判断两个坐标之间的驾车距离是否小于10公里
     *
     * @param origin      起点坐标
     * @param destination 终点坐标
     * @return 如果距离小于10公里则返回 true，否则返回 false
     */
    public boolean isDistanceLessThanTenKm(LatLng origin, LatLng destination) {
        Map<String, String> paramMap = new HashMap<>();
        paramMap.put(BaiduConstant.ORIGINS, origin.to());
        paramMap.put(BaiduConstant.DESTINATIONS, destination.to());
        paramMap.put(BaiduConstant.AK, baiduConfiguration.getAk());

        try {
            String response = HttpClientUtil.doGet(BaiduConstant.ROUTE_MATRIX_URL, paramMap);
            log.info("路径规划响应结果: {}", response);

            JSONObject jsonObject = JSON.parseObject(response);
            int status = jsonObject.getIntValue(BaiduConstant.STATUS);
            if (status != 0) {
                throw new BaiduException(BaiduConstant.ROUTE_MATRIX_FAILED + "，状态码：" + status);
            }

            JSONArray resultArray = jsonObject.getJSONArray(BaiduConstant.RESULT);
            if (resultArray == null || resultArray.isEmpty()) {
                throw new BaiduException(BaiduConstant.NO_ROUTE_FOUND);
            }

            JSONObject firstResult = resultArray.getJSONObject(0);
            JSONObject distanceObj = firstResult.getJSONObject(BaiduConstant.DISTANCE);
            if (distanceObj == null) {
                throw new BaiduException("未获取到距离信息");
            }

            int distance = distanceObj.getIntValue(BaiduConstant.VALUE); // 单位为米

            return distance < 10_000; // 小于10公里返回true

        } catch (Exception e) {
            log.error("调用百度地图API失败", e);
            throw new BaiduException(BaiduConstant.ROUTE_MATRIX_FAILED);
        }
    }


}



