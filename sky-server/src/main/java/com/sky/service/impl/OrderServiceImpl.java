package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.Utils.BaiduUtil;
import com.sky.constant.BaiduConstant;
import com.sky.constant.MessageConstant;
import com.sky.context.BaseContext;
import com.sky.dto.OrdersSubmitDTO;
import com.sky.entity.*;
import com.sky.exception.BaiduException;
import com.sky.exception.OrderBusinessException;
import com.sky.mapper.*;
import com.sky.result.PageResult;
import com.sky.service.OrderService;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private AddressBookMapper addressBookMapper;
    @Autowired
    private ShoppingMapper shoppingMapper;
    @Autowired
    private OrderDetailMapper orderDetailMapper;
    @Autowired
    private ShoppingMapper ShoppingMapper;



    private String address1 = "上海市浦东新区航都路18号";
    @Autowired
    private BaiduUtil baiduUtil;


    @Override
    public OrderSubmitVO orderSubmit(OrdersSubmitDTO oDTO) {

        Long userId = BaseContext.getCurrentId();

        User user = userMapper.getUserById(userId);

        AddressBook addByid = addressBookMapper.getById(oDTO.getAddressBookId());

        List<ShoppingCart> list = shoppingMapper.list(userId);
        if (list == null || list.isEmpty()) {
            log.warn("用户 {} 的购物车为空，无法生成订单明细", userId);
            return null;
        }


        LatLng lat1 = baiduUtil.getLatitudeAndLongitude(address1);
        LatLng lat2 = baiduUtil.getLatitudeAndLongitude(addByid.getProvinceName() + addByid.getCityName() + addByid.getDistrictName() + addByid.getDetail());

        if(!baiduUtil.isDistanceLessThanTenKm(lat1, lat2)) {
            throw new BaiduException(BaiduConstant.DISTANCE_OUT_OF_DELIVERY);
        }


        //组装数据
        Orders build = Orders.builder()
                .number(String.valueOf(System.currentTimeMillis()))
                .status(Orders.PENDING_PAYMENT)
                .userId(userId)
                .addressBookId(oDTO.getAddressBookId())
                .orderTime(LocalDateTime.now())
                .payMethod(oDTO.getPayMethod())
                .payStatus(Orders.UN_PAID)
                .amount(oDTO.getAmount())
                .remark(oDTO.getRemark())
                .userName(user.getName())
                .phone(user.getPhone())
                .address(addByid.getProvinceName() + addByid.getCityName() + addByid.getDistrictName() + addByid.getDetail())
                .consignee(addByid.getConsignee())
                .cancelReason(null)
                .rejectionReason(null)
                .cancelTime(null)
                .estimatedDeliveryTime(oDTO.getEstimatedDeliveryTime())
                .deliveryStatus(oDTO.getDeliveryStatus())
                .deliveryTime(null)
                .packAmount(oDTO.getPackAmount())
                .tablewareNumber(oDTO.getTablewareNumber())
                .tablewareStatus(oDTO.getDeliveryStatus())
                .build();


        System.out.println(build.toString());
        //将数据存入数据库
        Long id = orderMapper.orderSubmit(build);


        ArrayList<OrderDetail> orderDetail = new ArrayList<>();


        for (ShoppingCart shoppingCart : list) {
            OrderDetail build1 = OrderDetail.builder()
                    .name(shoppingCart.getName())
                    .image(shoppingCart.getImage())
                    .orderId(build.getId())
                    .dishId(shoppingCart.getDishId())
                    .setmealId(shoppingCart.getSetmealId())
                    .dishFlavor(shoppingCart.getDishFlavor())
                    .number(shoppingCart.getNumber())
                    .amount(shoppingCart.getAmount())
                    .build();
            orderDetail.add(build1);
        }

        orderDetailMapper.addList(orderDetail);


        OrderSubmitVO build1 = OrderSubmitVO.builder()
                .id(id)
                .orderNumber(build.getNumber())
                .orderAmount(build.getAmount())
                .orderTime(build.getOrderTime())
                .build();

        return build1;

    }

    @Override
    public List<OrderVO> orderDerail(Long id) {


        List<OrderVO> list = orderMapper.orderDerail(id, null, null);

        log.info(list.toString());
        return list;
    }


    @Override
    public PageResult orderList(Integer page, Integer pageSize, Long status) {
        Long currentId = BaseContext.getCurrentId();

        PageHelper.startPage(page, pageSize);
        Page<OrderVO> list = (Page<OrderVO>) orderMapper.orderDerail(null, currentId, status);

        List<OrderVO> result = list.getResult();

        for (OrderVO orderVO : result) {
            List<OrderDetail> list1 = orderDetailMapper.getById(orderVO.getId());
            orderVO.setOrderDetailList(list1);
        }

        PageResult build = PageResult.builder()
                .total(list.getTotal())
                .records(result)
                .build();
        return build;
    }

    @Override
    public void cancel(Long id) {
        Orders or = orderMapper.getById(id);
        if (Objects.isNull(or)) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }

        or.setStatus(Orders.CANCELLED);
        or.setCancelTime(LocalDateTime.now());
        orderMapper.update(or);
    }

    @Override
    @Transactional()
    public void repetition(Long id) {

        Long userId = BaseContext.getCurrentId();

        Orders byId = orderMapper.getById(id);
        List<OrderDetail> list = orderDetailMapper.getByid(byId.getId());
        if (Objects.isNull(byId)) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }
        byId.setId(null);
        byId.setNumber(String.valueOf(System.currentTimeMillis()));
        byId.setStatus(Orders.PENDING_PAYMENT);
        byId.setOrderTime(LocalDateTime.now());
        byId.setCheckoutTime(null);
        byId.setPayStatus(Orders.UN_PAID);
        byId.setCancelReason(null);
        byId.setRemark(null);
        byId.setRejectionReason(null);
        byId.setCancelTime(null);
        byId.setEstimatedDeliveryTime(null);


        orderMapper.orderSubmit(byId);
        for (OrderDetail or : list) {
            ShoppingCart build = ShoppingCart.builder()
                    .name(or.getName())
                    .userId(userId)
                    .dishId(or.getDishId())
                    .setmealId(or.getSetmealId())
                    .dishFlavor(or.getDishFlavor())
                    .number(or.getNumber())
                    .amount(or.getAmount())
                    .image(or.getImage())
                    .createTime(LocalDateTime.now())
                    .build();
            ShoppingMapper.addCart(build);
            or.setOrderId(byId.getId());
        }


    }


}
