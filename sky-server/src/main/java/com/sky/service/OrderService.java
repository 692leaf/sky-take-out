package com.sky.service;

import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.PageResult;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;

import java.util.List;

public interface OrderService {
    OrderSubmitVO orderSubmit(OrdersSubmitDTO ordersSubmitDTO);

    List<OrderVO> orderDerail(Long id);

    PageResult orderList(Integer page, Integer pageSize, Long status);

    void cancel(Long id);

    void repetition(Long id);
}
