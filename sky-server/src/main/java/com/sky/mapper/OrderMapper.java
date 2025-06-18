package com.sky.mapper;

import com.sky.entity.Orders;
import com.sky.vo.OrderVO;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface OrderMapper {




    List<OrderVO> orderDerail(Long id, Long userId, Long status);



    Long orderSubmit(Orders build);



    @Select("select * from orders where id = #{id} ")
    Orders getById(Long id);


    void update(Orders orders);

@Select("select * from orders where status =#{status} and order_time<#{ldt1}")
    List<Orders> findByTime(LocalDateTime ldt1,Integer status);
}
