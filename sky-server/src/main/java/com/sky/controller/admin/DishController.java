package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.mapper.DishMapper;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 11:19
 * @Description:
 */
@RestController
@Api(tags = "后台菜品管理")
@RequestMapping("/admin/dish")
public class DishController {


    @Autowired
    private DishService dishService;


    @PostMapping
    @ApiOperation(value = "新增菜品")

    public Result<String> postDish(@RequestBody DishDTO dish) {
        dishService.postDish(dish);
        return Result.success();



    }

    @GetMapping("page")
    public Result<PageResult> getDishSize(DishPageQueryDTO query) {

        PageResult dishList = dishService.getDishSize(query);
return Result.success(dishList);

    }

    @GetMapping("{id}")
    public Result<DishVO> getDishById(@PathVariable Integer id){
        DishVO dv = dishService.getDishById(id);
        return Result.success(dv);
    }


    @DeleteMapping
    public Result<String> deleteDishById(@RequestParam List<Integer> ids){
        dishService.deleteDishById(ids);
        return Result.success();
    }

    @PutMapping
    public Result<String> updateDish(@RequestBody DishDTO dish){

        System.out.println(dish.toString());
        dishService.updateDish(dish);

        return Result.success();

    }


    @PostMapping("/status/{status}")
    public Result<String> updateStatus(@PathVariable Integer status ,Integer id){
        System.out.println(status);
        System.out.println(id);
        dishService.updateStatus(id, status);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation(value = "根据分类id获取菜品列表")
    public Result<List<DishVO>> getDishByIds(Integer categoryId) {

        List<DishVO> list = dishService.getDishByIds(categoryId);
        return Result.success(list);
    }

}
