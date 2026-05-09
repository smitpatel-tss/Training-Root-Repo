package com.techlabs.employeeapp.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class EmployeeCreationDto {
    private String name;
    private Double salary;
    private Long departmentId;
}
