package com.techlabs.department_service.service;

import com.techlabs.department_service.dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="employee-service")
public interface EmployeeApiClient {
    @GetMapping("/empapp/employees/departments/{departmentId}")
    List<EmployeeDto> getEmployeesWithDept(@PathVariable Long departmentId);

}