package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 11:37
 * @Description:
 */
@Mapper
public interface DishFlavorMapper {


    void postDishFlavors(Long id, List<DishFlavor> flavors);

    @Select("SELECT * FROM dish_flavor WHERE dish_id = #{id}")
    List<DishFlavor> getDishById(Integer id);

    void deleteDishFlavors(List<Integer> ids);

    @Delete("DELETE FROM dish_flavor WHERE dish_id = #{id}")
    void deleteDishFlavorsById(Long id);
}
