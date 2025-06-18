//package com.sky.task;
//
//import com.sky.entity.Orders;
//import com.sky.mapper.OrderMapper;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Slf4j
//@Component
//public class Task {
//
//
//    @Autowired
//    private OrderMapper orderMapper;
//
//    @Scheduled(cron = "0/5 * * * * ?")
//    public void test111() {
//
//
//        try {
//            LocalDateTime ldt1 = LocalDateTime.now().plusMinutes(-15);
//            List<Orders> list = orderMapper.findByTime(ldt1,Orders.PENDING_PAYMENT);
//
//            if (list != null && list.size() > 0) {
//                list.forEach(order -> {
//                    order.setStatus(Orders.CANCELLED);
//                    order.setCancelReason("支付超时，自动取消");
//                    order.setCancelTime(LocalDateTime.now());
//                    orderMapper.update(order);
//                });
//            }
//            System.out.print("\nScheduled执行了\n");
//        } catch (Exception e) {
//            log.error("定时任务异常");
//            throw new RuntimeException(e);
//        }
//    }
//
//
//    @Scheduled(cron = "*/5 * * * * ?")
//    public void test112() {
//
//
//        try {
//            LocalDateTime ldt1 = LocalDateTime.now().plusMinutes(-60);
//            List<Orders> list = orderMapper.findByTime(ldt1,Orders.DELIVERY_IN_PROGRESS);
//
//            if (list != null && list.size() > 0) {
//                list.forEach(order -> {
//                    order.setStatus(Orders.COMPLETED);
//                    order.setCancelReason("订单已完成，自动确认");
//                    order.setCancelTime(LocalDateTime.now());
//                    orderMapper.update(order);
//                });
//            }
//            System.out.print("\nScheduled执行了\n");
//        } catch (Exception e) {
//            log.error("定时任务异常");
//            throw new RuntimeException(e);
//        }
//    }
//
//}
