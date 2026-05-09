package com.techlabs.employeeapp.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class EmployeeResponse {
    private EmployeeDto employee;
    private DepartmentDto department;
}
