package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.CacheConstant;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.result.PageResult;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 11:25
 * @Description:
 */
@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;


    @Autowired
    private DishFlavorMapper dishFlavorMapper;

    @Autowired
    private SetmealDishMapper setmealDishMapper;

    @Override
    @Transactional
    @CachePut(cacheNames = CacheConstant.NAME_FISH_KEY, key = "#dishDTO.id")
    public void postDish(DishDTO dishDTO) {

        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO,dish);
        Long id =dishMapper.postDish(dish).longValue();


        List<DishFlavor> flavors = dishDTO.getFlavors();
        if(flavors!=null && flavors.size()>0){
            dishFlavorMapper.postDishFlavors(id,flavors);
        }
    }
    @Override
    @Cacheable(cacheNames = CacheConstant.NAME_FISH_KEY, key = "#query.id")
    public PageResult getDishSize(DishPageQueryDTO query) {
        PageHelper.startPage(query.getPage(),query.getPageSize());
        Page<DishVO> dishes = dishMapper.getDishSize(query);
        return PageResult.builder().total(dishes.getTotal()).records(dishes.getResult()).build();
    }

    @Override

    @Cacheable(cacheNames = CacheConstant.NAME_FISH_KEY, key = "#id")
    public DishVO getDishById(Integer id) {

        DishVO dc = dishMapper.getDishById(id);
        List<DishFlavor> flavors = dishFlavorMapper.getDishById(id);
        dc.setFlavors(flavors);
        System.out.println(dc.toString());
        return dc;
    }

    @Override
    @CacheEvict(cacheNames = CacheConstant.NAME_FISH_KEY, allEntries = true)
    public void deleteDishById(List<Integer> ids) {
        //判断是否有菜品在售
        for (Integer id : ids) {

            Integer status= dishMapper.findStatusById(id);
            if(status== StatusConstant.ENABLE){
                throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
            }
        }

        Integer count = setmealDishMapper.findSetmealByDishId(ids);
        if(count!=0){
            throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
        }

        dishMapper.deleteDishById(ids);
        dishFlavorMapper.deleteDishFlavors(ids);



    }

    @Override

    @Transactional()
    @CachePut(cacheNames = CacheConstant.NAME_FISH_KEY,key = "dishDto.id")
    public void updateDish(DishDTO dishDto) {

        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDto,dish);
        dishMapper.updateDish(dish);

        dishFlavorMapper.deleteDishFlavorsById(dish.getId());
        if(dishDto.getFlavors().size()>0){
        dishFlavorMapper.postDishFlavors(dish.getId(), dishDto.getFlavors());

        }


    }

    @Override
    @CachePut(cacheNames = CacheConstant.NAME_FISH_KEY,key = "dishDto.id")
    public void updateStatus(Integer id , Integer  status) {
        dishMapper.updateStatus(id,status);
    }

    @Override
    public List<DishVO> getDishByIds(Integer categoryId) {

        List<DishVO> list = dishMapper.getDishByIds(categoryId);

        return list;

    }

    @Override
    public List<DishVO> getDishByCategoryId(Integer categoryId) {
        List<DishVO> list = dishMapper.getDishByCategoryId(categoryId);
        return list;
    }


}
