package com.sky.service;

import com.sky.dto.UserLoginDTO;
import com.sky.vo.UserLoginVO;

import java.io.IOException;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 11:50
 * @Description:
 */
public interface UserLoginService {
    UserLoginVO login(UserLoginDTO userLoginDTO) throws IOException;
}
