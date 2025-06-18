package com.sky.service;

import com.sky.vo.SetmealVO;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 17:42
 * @Description:
 */
public interface UserService {
    List<SetmealVO> getSetmealList(Integer categoryId);
}
