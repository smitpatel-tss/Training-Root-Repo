package com.tss.studentapp.controller;

import com.tss.studentapp.dto.StudentRequest;
import com.tss.studentapp.entity.Student;
import com.tss.studentapp.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Map<String, String> createStudent(@Valid @RequestBody StudentRequest request) {
        service.saveStudent(request);
        return Map.of("message", "Student saved successfully");
    }

    @GetMapping
    public List<Student> createStudent() {
        return service.getAllStudents();
    }

}