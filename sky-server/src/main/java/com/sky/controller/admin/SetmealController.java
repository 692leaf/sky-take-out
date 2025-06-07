package com.sky.controller.admin;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import com.sky.vo.SetmealVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 14:51
 * @Description:
 */
@RestController
@RequestMapping("/admin/setmeal")
public class SetmealController {

@Autowired
    SetmealService setmealService;

    @GetMapping("/page")
    @ApiOperation(value = "分页查询套餐信息")
    public Result<PageResult> getSetmealBySize(SetmealPageQueryDTO query) {
        System.out.println(query.toString());
        PageResult pr = setmealService.getSetmealBySize(query);
        return Result.success(pr);
    }

    @PostMapping()
    @ApiOperation(value = "新增套餐信息")
    public Result<String> postSetmeal(@RequestBody SetmealDTO setmealDTO){

        setmealService.postSetmeal(setmealDTO);
        return Result.success();
    }

    @PutMapping()
    @ApiOperation(value = "修改套餐信息")
    public Result<String> putSetmeal(@RequestBody SetmealDTO setmealDTO){

        setmealService.putSetmeal(setmealDTO);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<SetmealVO> getSetmealById(@PathVariable Long id){

        SetmealVO vo = setmealService.getSetmealById(id);
        return Result.success(vo);
    }

    @PostMapping("/status/{status}")
    public Result<String> status(@PathVariable Integer status , Integer id){

        setmealService.status(status,id);
        return Result.success();

    }

    @DeleteMapping()
    public Result<String> deleteSetmealById(@RequestParam List<Long> ids) {

        setmealService.deleteSetmealById(ids);
        return Result.success();
    }


}
