package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationTypeMapper;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 11:25
 * @Description:
 */
@Mapper
public interface DishMapper {
    @AutoFill(OperationTypeMapper.INSERT)
    Integer postDish(Dish dish);

    Page<DishVO> getDishSize(DishPageQueryDTO query);

    @Select("select di.*,ca.name as categoryName from dish as di left join category as ca on di.category_id = ca.id   where di.id = #{id}")
    DishVO getDishById(Integer id);

    @Select("select status from dish where id = #{id}")
    Integer findStatusById(Integer id);

    void deleteDishById(List<Integer> ids);

    @AutoFill(OperationTypeMapper.UPDATE)
    void updateDish(DishDTO dish);

    @AutoFill(OperationTypeMapper.UPDATE)
    void updateDish(Dish dish);

    @Update("update dish set status = #{status} where id = #{id}")
    void updateStatus(Integer id , Integer status);


    @Select("select * from dish where category_id = #{categoryId}")
    List<DishVO> getDishByIds(Integer categoryId);

    List<DishVO> getDishByCategoryId(Integer categoryId);






}
