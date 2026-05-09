package com.techlabs.employeeapp.service;

import com.techlabs.employeeapp.config.EmployeeConfig;
import com.techlabs.employeeapp.dto.*;
import com.techlabs.employeeapp.entity.Employee;
import com.techlabs.employeeapp.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    //    private final RestTemplate restTemplate;
//    private final WebClient webClient;
    private final DeptApiClient deptApiClient;

    @Override
    public EmployeeDto getEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("ID not found: " + employeeId));

        EmployeeDto dto = new EmployeeDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setName(employee.getName());
        dto.setSalary(employee.getSalary());
        dto.setDepartmentId(employee.departmentId);

        return dto;
    }

    @Override
    public EmployeeResponse getEmployeeWithDept(Long employeeId) {
        EmployeeDto employeeDto = getEmployee(employeeId);
//        ResponseEntity<DepartmentDto> department=restTemplate.getForEntity("http://localhost:8080/deptapp/departments/"+employeeDto.getDepartmentId(),DepartmentDto.class);

//        DepartmentDto departmentDto=webClient.get()
//                .uri("http://localhost:8080/deptapp/departments/"+employeeDto.getDepartmentId())
//                .retrieve()
//                .bodyToMono(DepartmentDto.class)
//                .block();
        DepartmentDto departmentDto = deptApiClient.departmentApiClient(employeeDto.getDepartmentId());
        EmployeeResponse response = new EmployeeResponse();
        response.setEmployee(employeeDto);
        response.setDepartment(departmentDto);


        return response;
    }

    @Override
    public EmployeeDto postEmployee(EmployeeCreationDto employeeCreationDto) {
        DepartmentDto departmentDto = deptApiClient.departmentApiClient(employeeCreationDto.getDepartmentId());

        if (departmentDto == null) {
            throw new RuntimeException("Department Not Found.");
        }

        Employee employee = new Employee();
        employee.setDepartmentId(employeeCreationDto.getDepartmentId());
        employee.setName(employeeCreationDto.getName());
        employee.setSalary(employeeCreationDto.getSalary());

        employee.setEmployeeId(employeeRepository.save(employee).getEmployeeId());

        EmployeeDto dto = new EmployeeDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setName(employee.getName());
        dto.setSalary(employee.getSalary());
        dto.setDepartmentId(employee.departmentId);

        return dto;

    }

    public EmployeeDto changeDept(ChangeDeptReq req) {
        Optional<Employee> employee1 = employeeRepository.findById(req.getEmployeeId());
        Employee employee = employee1.get();

        if (employee == null) {
            throw new RuntimeException("No Employee Found");

        }

        DepartmentDto departmentDto = deptApiClient.departmentApiClient(req.getDepartmentId());
        if (departmentDto == null) {
            throw new RuntimeException("No Department Found");

        }

        EmployeeDto dto = new EmployeeDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setName(employee.getName());
        dto.setSalary(employee.getSalary());
        dto.setDepartmentId(employee.departmentId);

        return dto;
    }

    @Override
    public List<EmployeeDto> getEmployeeWithDeptId(Long deptId) {
        List<Employee> employees;
        employees=employeeRepository.findByDepartmentId(deptId);
        List<EmployeeDto> employeeDtoList=new ArrayList<>();

        for(Employee employee:employees){
            EmployeeDto dto = new EmployeeDto();
            dto.setEmployeeId(employee.getEmployeeId());
            dto.setName(employee.getName());
            dto.setSalary(employee.getSalary());
            dto.setDepartmentId(employee.departmentId);
            employeeDtoList.add(dto);
        }
        return employeeDtoList;
    }

    @Override
    @CircuitBreaker(name = "departmentService", fallbackMethod = "getDepartmentFallback")
    public ApiResponse<Employee> getEmployeeWithDepartment(Long employeeId) {

        EmployeeDto employee = getEmployee(employeeId);

//        ResponseEntity<DepartmentDto> departmentResponse =  restTemplate.getForEntity("http://localhost:8080/deptapp/departments/"+employee.getDepartmentId(),
//                DepartmentDto.class);

//        DepartmentDto department= webClient.get()
//                .uri("http://localhost:8080/deptapp/departments/"+employee.getDepartmentId())
//                .retrieve()
//                .bodyToMono(DepartmentDto.class)
//                .block();

        DepartmentDto department = departmentApiClient.getDepartment(employee.getDepartmentId());


        EmployeeDto dto = new EmployeeDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setName(employee.getName());
        dto.setSalary(employee.getSalary());
        dto.setDepartmentId(department.departmentId);

        return response;

    }

    public ApiResponse getDepartmentFallback(Long employeeId, Exception exception) {
        EmployeeDto employee = getEmployee(employeeId);

        DepartmentDto department = new DepartmentDto();
        department.setDepartmentId(employee.getDepartmentId());
        department.setDepartmentName("Information Technology");


        ApiResponse response = new ApiResponse();
        response.setEmployee(employee);
        response.setDepartment(department);

        return response;
    }
}
