package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.SetmealVO;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 15:13
 * @Description:
 */

public interface SetmealService {


    PageResult getSetmealBySize(SetmealPageQueryDTO query);

    void postSetmeal(SetmealDTO setmealDTO);

    void putSetmeal(SetmealDTO setmealDTO);

    SetmealVO getSetmealById(Long id);

    void status(Integer status, Integer id);

    void deleteSetmealById(List<Long> ids);
}
