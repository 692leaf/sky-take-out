package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.SetmealDish;
import com.sky.enumeration.OperationTypeMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 16:48
 * @Description:
 */
@Mapper
public interface SetmealDishMapper {
    Integer findSetmealByDishId(List<Integer> ids);




    void addSetmealDish(Long id, List<SetmealDish> sds);

    @Delete("DELETE FROM setmeal_dish WHERE setmeal_id = #{id}")
    void deleteSetmealDish(Long id);

    @Select("select * from setmeal_dish where setmeal_id = #{id}")
    List<SetmealDish> getSetmealDish(Long id);
}
