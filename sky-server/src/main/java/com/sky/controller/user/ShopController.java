package com.sky.controller.user;

import com.sky.result.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

/**
 * @Author:葛子健
 * @Date: 2025/06/09 19:24
 * @Description:
 */
@RestController
@Slf4j
@RequestMapping("/user/shop")
public class ShopController {


    @Autowired
    private RedisTemplate redisTemplate;

    public static final String KEY = "SHOP_STATUS";

    @ApiOperation(value = "获取商铺状态")
    @GetMapping("/status")
    public Result<Integer> getShopStatus() {
        Integer o = (Integer) redisTemplate.opsForValue().get(KEY);
        log.info("获取商铺状态：{}", o == 1 ? "营业中" : "休息中");
        return Result.success(o);
    }





}
