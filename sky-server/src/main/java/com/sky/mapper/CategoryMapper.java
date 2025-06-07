package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 16:06
 * @Description:
 */
@Mapper
public interface CategoryMapper {
    Page<Category> getCategoryPage(CategoryPageQueryDTO cpqd);

    void putCategory(Category build);
        @Insert("insert into category (type, name, sort, status, create_time, update_time, create_user, update_user) values (#{type}, #{name}, #{sort}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
        void postCategory(Category build);

    @Select("select type from category where id = #{id}")
    Long findDishOrSetmeal(Integer id);

    @Select("select count(*) from dish where category_id = #{id}")
    Integer findDish(Integer id);

    @Select("select count(*) from setmeal where category_id = #{id}")
    Integer findSetmeal(Integer id);

    @Delete("delete from category where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from category where type = #{type}")
    List<Category> list(Integer type);
}
