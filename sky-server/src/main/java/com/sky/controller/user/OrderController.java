package com.sky.controller.user;

import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/order")
public class OrderController {


    @Autowired
    private OrderService orderService;


    @PostMapping("/submit")
    @ApiOperation("用户提交订单")
    public Result<OrderSubmitVO> orderSubmit(@RequestBody OrdersSubmitDTO ordersSubmitDTO) {
        System.out.println(ordersSubmitDTO+"----------------------------------------------------------------------\n\n\n");
        OrderSubmitVO os =orderService.orderSubmit(ordersSubmitDTO);

        return Result.success(os);
    }


    @GetMapping("/orderDetail/{id}")
    public Result<List<OrderVO>> orderDerail(@PathVariable Long id){
        List<OrderVO> list = orderService.orderDerail(id);

        return Result.success(list);
    }

    @GetMapping("/historyOrders")
    public Result<PageResult> orderList(
            Integer page,
            Integer pageSize,
            Long status
    ){
        PageResult page1 = orderService.orderList(page,pageSize,status);
        return Result.success(page1);
    }



    @PutMapping("/cancel/{id}")
    @ApiOperation("取消订单")
    public Result<String> cancel(@PathVariable Long id){

        orderService.cancel(id);
        return  Result.success();
    }

    @PostMapping("/repetition/{id}")
    @ApiOperation("再来一单")
    public Result<String> repetition(@PathVariable Long id){
        orderService.repetition(id);
        return  Result.success();
    }


}
