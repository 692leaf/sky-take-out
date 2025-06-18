package com.sky.mapper;

import com.sky.entity.User;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 17:43
 * @Description:
 */
@Mapper
public interface UserMapper {

    @Select("SELECT * FROM setmeal WHERE category_id = #{categoryId}")
    List<SetmealVO> getSetmealList(Integer categoryId);

    @Select("select * from user where id =#{userId} ")
    User getUserById (Long userId);

}
