package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 16:02
 * @Description:
 */

@RestController
@RequestMapping("/admin/category")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    //查询所有分类
    @GetMapping("page")
    @ApiOperation(value = "分页查询所有分类", notes = "分页查询所有分类")
    public Result<PageResult> getCategoryPage(CategoryPageQueryDTO categoryPageQueryDTO) {
        PageResult pageResult = categoryService.getCategoryPage(categoryPageQueryDTO);
        return Result.success(pageResult);
    }


    @PutMapping()
    @ApiOperation(value = "修改分类", notes = "修改分类")
    public Result<String> putCategory(@RequestBody CategoryDTO categoryDTO) {

        System.out.println(categoryDTO.toString());
        categoryService.putCategory(categoryDTO);
        return Result.success("修改成功");
    }

    @PostMapping("/status/{status}")
    public Result<String> postStatus(@PathVariable Integer status , Integer id) {
        categoryService.postStatus(status,id);
        return Result.success("修改成功");
    }
    @PostMapping()
    public Result<String> postCategory(@RequestBody CategoryDTO categoryDTO) {
        categoryService.postCategory(categoryDTO);
        return Result.success();



    }

    @DeleteMapping()
    public Result<String> deleteCategory(Integer id ) {

        categoryService.deleteCategory(id);
        return Result.success();
    }

    @GetMapping("/list")
    public Result<List<Category>> list(Integer type){
            List<Category> list = categoryService.list(type);

        return Result.success(list);
    }


}



