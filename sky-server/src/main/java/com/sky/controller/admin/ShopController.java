package com.sky.controller.admin;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:葛子健
 * @Date: 2025/06/09 18:01
 * @Description:
 */

@Api(tags = "商铺管理状态接口")
@RestController(value = "adminShopController")
@RequestMapping("/admin/shop")
@Slf4j
public class ShopController {

    @Autowired
    private RedisTemplate redisTemplate;

    public static final String KEY = "SHOP_STATUS";
    @ApiOperation(value = "设置商铺状态")
    @PutMapping("/{status}")
    public Result<String> setShopStatus(@PathVariable Integer status){
        log.info("设置商铺状态：{}", status==1? "营业中":"休息中");
        redisTemplate.opsForValue().set(KEY,status);
        return Result.success();
    }
}
