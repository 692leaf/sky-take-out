package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 11:25
 * @Description:
 */
public interface DishService {
    void postDish(DishDTO dish);

    PageResult getDishSize(DishPageQueryDTO query);

    DishVO getDishById(Integer id);

    void deleteDishById(List<Integer> ids);

    void updateDish(DishDTO dish);

    void updateStatus(Integer id , Integer   status);

    List<DishVO> getDishByIds(Integer categoryId);

    List<DishVO> getDishByCategoryId(Integer categoryId);
}
