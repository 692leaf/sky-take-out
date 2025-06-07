package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.awt.*;
import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 16:05
 * @Description:
 */
public interface CategoryService {
    PageResult getCategoryPage(CategoryPageQueryDTO categoryPageQueryDTO);

    void putCategory(CategoryDTO categoryDTO);

    void postStatus(Integer status, Integer id);

    void postCategory(CategoryDTO categoryDTO);

    void deleteCategory(Integer id);


    List<Category> list(Integer type);
}
