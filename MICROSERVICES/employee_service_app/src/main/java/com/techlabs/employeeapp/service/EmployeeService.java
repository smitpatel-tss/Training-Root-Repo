package com.techlabs.employeeapp.service;

import com.techlabs.employeeapp.dto.ChangeDeptReq;
import com.techlabs.employeeapp.dto.EmployeeCreationDto;
import com.techlabs.employeeapp.dto.EmployeeDto;
import com.techlabs.employeeapp.dto.EmployeeResponse;

import java.util.List;


public interface EmployeeService {

    EmployeeDto getEmployee(Long employeeId);
    EmployeeResponse getEmployeeWithDept(Long employeeId);
    EmployeeDto postEmployee(EmployeeCreationDto employeeCreationDto);
    EmployeeDto changeDept(ChangeDeptReq req);
    List<EmployeeDto> getEmployeeWithDeptId(Long deptId);
}
