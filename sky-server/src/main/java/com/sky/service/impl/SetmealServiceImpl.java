package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.enumeration.OperationTypeMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.SetmealService;
import com.sky.vo.SetmealVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 15:13
 * @Description:
 */
@Service
public class SetmealServiceImpl implements SetmealService {


    @Autowired
    private SetmealMapper setmealMapper;


    @Autowired
    private SetmealDishMapper setmealDishMapper;

    @Override
    public PageResult getSetmealBySize(SetmealPageQueryDTO query) {

        PageHelper.startPage(query.getPage(), query.getPageSize());

        Page<SetmealVO> page = setmealMapper.getSetmealBySize(query);

        PageResult pageResult = new PageResult();
        pageResult.setTotal(page.getTotal());
        pageResult.setRecords(page.getResult());

        for (SetmealVO setmealVO : page) {
            System.out.println(setmealVO.toString());
        }


        return  pageResult;
    }

    @Override
    @Transactional

    public void postSetmeal(SetmealDTO setmealDTO) {

        Setmeal setmeal = new Setmeal();

        BeanUtils.copyProperties(setmealDTO,setmeal);
        Long id = setmealMapper.postSetmeal(setmeal);

        setmealDishMapper.addSetmealDish(id,setmealDTO.getSetmealDishes());


    }

    @Override
    @Transactional
    public void putSetmeal(SetmealDTO setmealDTO) {

        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO,setmeal);

        setmealMapper.putSetmeal(setmeal);

        setmealDishMapper.deleteSetmealDish(setmeal.getId());


        setmealDishMapper.addSetmealDish(setmeal.getId(),setmealDTO.getSetmealDishes());

    }

    @Override
    @Transactional
    public SetmealVO getSetmealById(Long id) {
        SetmealVO setmealVO = new SetmealVO();


        SetmealVO vo = setmealMapper.getSetmealById(id);

        List<SetmealDish> list = setmealDishMapper.getSetmealDish(id);
        vo.setSetmealDishes(list);
        return vo;
    }

    @Override
    public void status(Integer status, Integer id) {
        setmealMapper.status(status,id);
    }

    @Override
    @Transactional
    public void deleteSetmealById(List<Long> ids) {

        setmealMapper.deleteSetmealById(ids);
        for (Long id : ids) {
        setmealDishMapper.deleteSetmealDish(id);
        }

    }
}
