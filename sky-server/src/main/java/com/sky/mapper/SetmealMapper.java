package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationTypeMapper;
import com.sky.result.Result;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @Author:葛子健
 * @Date: 2025/06/05 15:14
 * @Description:
 */
@Mapper
public interface SetmealMapper {
    Page<SetmealVO> getSetmealBySize(SetmealPageQueryDTO query);


    Long postSetmeal(SetmealDTO setmealDTO);

    @AutoFill(value = OperationTypeMapper.INSERT)
    Long postSetmeal(Setmeal setmeal);

    @AutoFill(value = OperationTypeMapper.UPDATE)
    void putSetmeal(Setmeal setmeal);

    @Select("select * from setmeal where id = #{id}")
    SetmealVO getSetmealById(Long id);

    @Update("update setmeal set status = #{status} where id = #{id}")
    void status(Integer status, Integer id);


    void deleteSetmealById(List<Long> ids);
}
