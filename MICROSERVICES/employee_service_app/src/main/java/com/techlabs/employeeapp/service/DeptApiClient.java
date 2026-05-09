package com.techlabs.employeeapp.service;

import com.techlabs.employeeapp.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="department-service")
public interface DeptApiClient {
    @GetMapping("/deptapp/departments/{departmentId}")
   DepartmentDto departmentApiClient(@PathVariable Long departmentId);
}
