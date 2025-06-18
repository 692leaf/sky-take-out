package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.ShoppingMapper;
import com.sky.service.ShoppingCartService;
import com.sky.vo.DishVO;
import com.sky.vo.SetmealVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {


    @Autowired
    private ShoppingMapper shoppingMapper;


    @Autowired
    private DishMapper dishMapper;


    @Autowired
    private SetmealMapper setmealMapper;


    @Override
    public void addShoppingCart(ShoppingCartDTO shoppingCartDTO) {
        //创建一个新对象，用于添加数据
        ShoppingCart shoppingCart = new ShoppingCart();
        //将传入的数据直接复制进新的对象中
        BeanUtils.copyProperties(shoppingCartDTO, shoppingCart);
        //微信用户登录,获取用户ID
        shoppingCart.setUserId(BaseContext.getCurrentId());

        System.out.println(shoppingCartDTO);

        System.out.println(shoppingCart);
        //查询表中是否有数据



        List<ShoppingCart>list = shoppingMapper.getCart(shoppingCart);

        //如果已经存在了数据，就设置该数据的number数量+1
        if(list!=null && list.size()>0){
            //如果表中有数据，就把表中对应的数量取出来，在加在新的数据中
            ShoppingCart Cart1 = list.get(0);
            Cart1.setNumber(Cart1.getNumber()+1);

            shoppingMapper.upCart(Cart1);
        }else{
            //集合是空的，就往表中添加新数据
            if(shoppingCart.getDishId()!=null ){

                DishVO dishTemp = dishMapper.getDishById((shoppingCart.getDishId().intValue()));

                shoppingCart.setName(dishTemp.getName());
                shoppingCart.setImage(dishTemp.getImage());
                shoppingCart.setAmount(dishTemp.getPrice());
            }else {
                SetmealVO setmealTemp = setmealMapper.getSetmealById(shoppingCart.getSetmealId());
                shoppingCart.setName(setmealTemp.getName());
                shoppingCart.setImage(setmealTemp.getImage());
                shoppingCart.setAmount(setmealTemp.getPrice());
            }

            shoppingCart.setNumber(1);
            shoppingCart.setCreateTime(LocalDateTime.now());

            System.out.println(shoppingCart);
            shoppingMapper.addCart(shoppingCart);
        }

    }

    @Override
    public List<ShoppingCart> list() {
        List<ShoppingCart> list =shoppingMapper.list(null);
        return list;
    }

    @Override
    public void subShoppingCart(ShoppingCartDTO shoppingCartDTO) {

        ShoppingCart shoppingCart = new ShoppingCart();

        BeanUtils.copyProperties(shoppingCartDTO,shoppingCart);

        shoppingCart.setUserId(BaseContext.getCurrentId());

        List<ShoppingCart> cart = shoppingMapper.getCart(shoppingCart);

        if(cart!=null && cart.size()>0){
            ShoppingCart shoppingCart1 = cart.get(0);
            Integer number = shoppingCart1.getNumber();
            if(number==1){
                shoppingMapper.deleteShopping(shoppingCart1.getId());
            } else if (number>1) {
                shoppingCart1.setNumber(number-1);
                shoppingMapper.upCart(shoppingCart1);
            }
        }
    }

    @Override
    public void cleanShoppingCart() {

    Long userId = BaseContext.getCurrentId();

        shoppingMapper.cleanShoppingCart(userId);
    }
}
