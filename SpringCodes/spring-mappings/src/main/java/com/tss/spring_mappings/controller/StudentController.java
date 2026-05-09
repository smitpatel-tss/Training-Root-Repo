package com.tss.spring_mappings.controller;

import com.tss.spring_mappings.dto.*;
import com.tss.spring_mappings.entity.Student;
import com.tss.spring_mappings.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("studentApp")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/students")
    public ResponseEntity<StudentResponseDto> addNewStudent(@RequestBody StudentCreateRequestDto requestDto){
        return ResponseEntity.ok(service.addNewStudent(requestDto));
    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
        return ResponseEntity.ok(service.getAllStudents());
    }

    @GetMapping("/address/{id}")
    public ResponseEntity<AddressResponseDto> getStudentAddress(@PathVariable long id){
        return ResponseEntity.ok(service.getAddressOfStudent(id));
    }

    @PostMapping("/address/{id}")
    public ResponseEntity<AddressResponseDto> updateAddress(@PathVariable long id, @RequestBody AddressRequestDto requestDto){
        return ResponseEntity.ok(service.updateAddress(id,requestDto));
    }

    @PostMapping("/assignCourse")
    public ResponseEntity<CourseResponseDto> assignCourse(@RequestBody CourseEnrollDto enrollDto){
        return ResponseEntity.ok(service.assignCourseToStudent(enrollDto.getStudentId(),enrollDto.getCourseId()));
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<List<CourseResponseDto>> getAllCourses(@PathVariable long id){
        return ResponseEntity.ok(service.coursesOfStudent(id));
    }

    @PostMapping("/{studentId}/updateCourse/{currentCourseId}/{newCourseId}")
    public ResponseEntity<CourseResponseDto> updateCourse(@PathVariable long studentId,
                                                          @PathVariable long currentCourseId,
                                                          @PathVariable long newCourseId){
        return ResponseEntity.ok(service.updateCourse(
                studentId,
                currentCourseId,
                newCourseId));
    }

}
