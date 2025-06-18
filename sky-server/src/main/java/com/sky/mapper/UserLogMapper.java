package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 14:12
 * @Description:
 */
@Mapper
public interface UserLogMapper {

    @Select("select * from user where openid = #{openid} ")
    User findUserById(String openid);

    Long insertUser(User user);
}
