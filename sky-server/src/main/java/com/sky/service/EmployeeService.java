package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    void postEmp(EmployeeDTO employeeDTO);

    PageResult getEmpPage(EmployeePageQueryDTO empDTO);

    void status(Integer status, Integer id);

    Employee getgetEmpById(Integer id);

    void upDateEmp(EmployeeDTO employeeService);
}
