package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.mapper.CategoryMapper;
import com.sky.result.PageResult;
import com.sky.service.CategoryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 16:05
 * @Description:
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryMapper categoryMapper;


    @Override
    public PageResult getCategoryPage(CategoryPageQueryDTO cpqd) {

        PageHelper.startPage(cpqd.getPage(), cpqd.getPageSize());
           Page<Category> page = categoryMapper.getCategoryPage(cpqd);

        PageResult pageResult = PageResult.builder().total(page.getTotal()).records(page.getResult()).build();

        return pageResult;


    }

    @Override
    public void putCategory(CategoryDTO categoryDTO) {
        Category build = Category.builder().updateTime(LocalDateTime.now()).updateUser(BaseContext.getCurrentId()).build();

        BeanUtils.copyProperties(categoryDTO, build);


        System.out.println(build.toString());

        categoryMapper.putCategory(build);


    }

    @Override
    public void postStatus(Integer status, Integer id) {

        Category build = Category.builder().id(id.longValue()).status(status).build();

        categoryMapper.putCategory(build);
    }

    @Override
    public void postCategory(CategoryDTO ca) {


        Category build = Category.builder()
                .id(ca.getId())
                .name(ca.getName())
                .sort(ca.getSort())
                .type(ca.getType())
                .status(StatusConstant.DISABLE)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .createTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        categoryMapper.postCategory(build);


    }

    @Override
    public void deleteCategory(Integer id) {

        Long l = categoryMapper.findDishOrSetmeal(id);

        if(l==1){
            Integer number = categoryMapper.findDish(id);
            if(number>0){
                throw new DeletionNotAllowedException(MessageConstant.CATEGORY_BE_RELATED_BY_DISH);
            }
        }

        if(l==2){
            Integer number = categoryMapper.findSetmeal(id);
            if(number>0){
                throw new DeletionNotAllowedException(MessageConstant.CATEGORY_BE_RELATED_BY_SETMEAL);
            }



        }

        categoryMapper.deleteById(id);


    }

    @Override
    public List<Category> list(Integer type) {
        List<Category> list = categoryMapper.list(type);

        return list;

    }
}
