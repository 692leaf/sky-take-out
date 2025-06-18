package com.sky.service.impl;

import com.sky.mapper.UserMapper;
import com.sky.service.UserService;
import com.sky.vo.SetmealVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 17:42
 * @Description:
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<SetmealVO> getSetmealList(Integer categoryId) {


        List<SetmealVO> list = userMapper.getSetmealList(categoryId);

        return list;
    }
}
