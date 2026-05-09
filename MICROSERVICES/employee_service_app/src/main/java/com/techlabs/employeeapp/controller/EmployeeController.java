package com.techlabs.employeeapp.controller;

import com.techlabs.employeeapp.dto.ChangeDeptReq;
import com.techlabs.employeeapp.dto.EmployeeCreationDto;
import com.techlabs.employeeapp.dto.EmployeeDto;
import com.techlabs.employeeapp.dto.EmployeeResponse;
import com.techlabs.employeeapp.entity.Employee;
import com.techlabs.employeeapp.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empapp")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/employees/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployee(@PathVariable Long employeeId)
    {
        return ResponseEntity.ok(employeeService.getEmployee(employeeId));
    }

    @PostMapping("/employees")
    public ResponseEntity<EmployeeDto> postEmployee(@RequestBody EmployeeCreationDto employeeDetails)
    {
        return ResponseEntity.ok(employeeService.postEmployee(employeeDetails));
    }

    @PostMapping("/employees/changeDept")
    public ResponseEntity<EmployeeDto> changeDept(@RequestBody ChangeDeptReq req)
    {
        return ResponseEntity.ok(employeeService.changeDept(req));
    }

    @GetMapping("/employees/{employeeId}/department")
    public ResponseEntity<EmployeeResponse> getEmployeeWithDept(@PathVariable Long employeeId)
    {
        return ResponseEntity.ok(employeeService.getEmployeeWithDept(employeeId));
    }

    @GetMapping("/employees/departments/{departmentId}")
    public ResponseEntity<List<EmployeeDto>> getEmployeesWithDept(@PathVariable Long departmentId)
    {
        return ResponseEntity.ok(employeeService.getEmployeeWithDeptId(departmentId));
    }


}
