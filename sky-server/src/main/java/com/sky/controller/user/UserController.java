package com.sky.controller.user;

import com.sky.config.RedisConfiguration;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.mapper.UserMapper;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import com.sky.service.DishService;
import com.sky.service.UserService;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 16:02
 * @Description:
 */

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserService userService;

    @Autowired
    private DishService dishService;

    @Autowired
    private RedisTemplate redisTemplate;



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
    public Result<String> postStatus(@PathVariable Integer status, Integer id) {
        categoryService.postStatus(status, id);
        return Result.success("修改成功");
    }

    @PostMapping()
    public Result<String> postCategory(@RequestBody CategoryDTO categoryDTO) {
        categoryService.postCategory(categoryDTO);
        return Result.success();


    }

    @DeleteMapping()
    public Result<String> deleteCategory(Integer id) {

        categoryService.deleteCategory(id);
        return Result.success();
    }

    @GetMapping("/category/list")
    public Result<List<Category>> list(Integer type) {

        List<Category> list = categoryService.list(type);

        return Result.success(list);
    }


    @GetMapping("/setmeal/list")
    public Result<List<SetmealVO>> getSetmealList(Integer categoryId) {
        List<SetmealVO> lsit = userService.getSetmealList(categoryId);
        return Result.success(lsit);


    }


    @GetMapping("/dish/list")
    @ApiOperation(value = "根据分类id获取菜品列表")
    public Result<List<DishVO>> getDishByIds(Integer categoryId) {
        String key = "dish_";
        key+=categoryId;

        List<DishVO> list = (List<DishVO>)redisTemplate.opsForValue().get(key);

        if(!Objects.isNull(list) && list.size()>0) {
            log.info("redis已经存在数据"+list.toString());
            return Result.success(list);
        }


        list = dishService.getDishByCategoryId(categoryId);
        log.info("写入redis"+list.toString());
        redisTemplate.opsForValue().set(key,list);
        return Result.success(list);
    }


}



