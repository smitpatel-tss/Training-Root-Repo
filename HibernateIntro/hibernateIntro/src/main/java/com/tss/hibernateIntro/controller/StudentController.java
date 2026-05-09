package com.tss.hibernateIntro.controller;

import com.tss.hibernateIntro.dto.request.StudentRequestDto;
import com.tss.hibernateIntro.dto.response.StudentResponseDto;
import com.tss.hibernateIntro.entity.Student;
import com.tss.hibernateIntro.exception.ResourceNotFoundException;
import com.tss.hibernateIntro.exception.StudentException;
import com.tss.hibernateIntro.service.StudentServiceImpl;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import com.tss.hibernateIntro.exception.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/studentApp")
@Slf4j
public class StudentController {
    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    private final StudentServiceImpl service;

    public StudentController(StudentServiceImpl service) {
        this.service = service;
    }

    @PostMapping("/students")
    public StudentResponseDto addStudent(@Valid @RequestBody StudentRequestDto requestDto) {
        logger.info("Student Added");
        return service.addStudent(requestDto);
    }

    @GetMapping("/students")
    public Page<StudentResponseDto> getAllStudents(
            @RequestParam(defaultValue = "0") Integer pageNo,
            @RequestParam(defaultValue = "3") Integer size) throws ResourceNotFoundException {

        logger.info("Got all Students");

        return service.getAllStudents(pageNo, size);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeStudent(@PathVariable int id) {
        service.removeStudent(id);
        logger.info("Student Removed");
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable int id) throws ResourceNotFoundException {
        logger.info("Got Student with id: " + id);

        return new ResponseEntity<>(service.getStudentWithId(id), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@PathVariable int id, @RequestBody StudentRequestDto requestDto) {

        logger.info("Student Updated");
        return ResponseEntity.ok(service.updateStudent(id, requestDto));
    }
}