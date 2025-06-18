package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/10 16:50
 * @Description:
 */
@Mapper
public interface ShoppingMapper {


    @Select("SELECT * FROM shopping_cart")
    List<ShoppingCart> list(Long userId);


    List<ShoppingCart> getCart(ShoppingCart shoppingCart);


    void upCart(ShoppingCart shoppingCart);

    @Insert("insert into shopping_cart (name,image,user_id,dish_id,setmeal_id,dish_flavor,number,amount,create_time)values " +
            "(#{name},#{image},#{userId},#{dishId},#{setmealId},#{dishFlavor},#{number},#{amount},#{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void addCart(ShoppingCart shoppingCart);

    void sub(ShoppingCart shoppingCart);

    @Delete("delete from shopping_cart where id = #{id}")
    void deleteShopping(Long id);

    @Delete("delete from shopping_cart where user_id = #{userId}")
    void cleanShoppingCart(Long userId);
}
