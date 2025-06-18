package com.sky.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.sky.constant.JwtClaimsConstant;
import com.sky.constant.MessageConstant;
import com.sky.constant.WeChatUrl;
import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.UserLogMapper;
import com.sky.properties.JwtProperties;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserLoginService;
import com.sky.utils.HttpClientUtil;
import com.sky.utils.JwtUtil;
import com.sky.vo.UserLoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 11:51
 * @Description:
 */
@Service
public class UserLoginServiceImpl implements UserLoginService {

    @Autowired
    private WeChatProperties properties;

    @Autowired
    private UserLogMapper userLogMapper;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private JwtProperties jwtProperties;
    @Override
    public UserLoginVO login(UserLoginDTO uld) throws IOException {
        // 校验参数
        if (uld == null) {
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }

        // 构造请求参数的请求体
        HashMap<String, String> map = new HashMap<>();
        map.put(WeChatUrl.WECHAT_APPID_KEY, properties.getAppid());
        map.put(WeChatUrl.WECHAT_SECRET_KEY, properties.getSecret());
        map.put(WeChatUrl.WECHAT_CODE_KEY, uld.getCode());
        map.put(WeChatUrl.WECHAT_GRANT_TYPE_KEY, WeChatUrl.WECHAT_AUTHORIZATION);

        // 发送请求,获取openid
        String s = HttpClientUtil.doPost(WeChatUrl.WECHAT_LOGIN_URL, map);

        // ⚠ 添加空值判断，防止 NPE
        if (s == null || s.isEmpty()) {
            throw new LoginFailedException("微信登录失败：返回数据为空，请检查网络或参数");
        }


        // 解析openid，获得用户信息
        JSONObject jsonObject = JSONObject.parseObject(s);

        // 获取openid
        String openid = jsonObject.getString(WeChatUrl.WECHAT_OPENID);
        // 根据openid查询用户信息
        User user = userLogMapper.findUserById(openid);





        if (user == null) {
            user = User.builder()
                    .openid(openid)
                    .createTime(LocalDateTime.now())
                    .build();
            Long id = userLogMapper.insertUser(user);
            user.setId(id);
        }

        HashMap<String, Object> soh = new HashMap<>();
        soh.put(JwtClaimsConstant.USER_ID, user.getId());

        String jwt = JwtUtil.createJWT(jwtProperties.getUserSecretKey(), jwtProperties.getUserTtl(), soh);

        return UserLoginVO.builder().openid(openid).token(jwt).id(user.getId()).build();


    }
}
