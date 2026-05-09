package com.tss.spring_mappings.controller;

import com.tss.spring_mappings.dto.CourseCreateRequestDto;
import com.tss.spring_mappings.dto.CourseResponseDto;
import com.tss.spring_mappings.dto.InstructorAssignmentDto;
import com.tss.spring_mappings.dto.StudentResponseDto;
import com.tss.spring_mappings.service.CourseService;
import com.tss.spring_mappings.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentApp/course")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @Autowired
    private InstructorService instructorService;

    @PostMapping
    public ResponseEntity<CourseResponseDto> addNewCourse(@RequestBody CourseCreateRequestDto requestDto){
        return ResponseEntity.ok(courseService.addNewCourse(requestDto));
    }

    @GetMapping
    public ResponseEntity<List<CourseResponseDto>> getAllCourses(){
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping("/assignCourse")
    public ResponseEntity<CourseResponseDto> assignInstructor(@RequestBody InstructorAssignmentDto instructorAssignmentDto){
        return ResponseEntity.ok(courseService.assignInstructor(instructorAssignmentDto));
    }

    @GetMapping("instructorCourse/{id}")
    public ResponseEntity<List<CourseResponseDto>> getAllCourseOfInstructor(@PathVariable Long id){
        return ResponseEntity.ok(instructorService.getAllCoursesOfInstructor(id));
    }

    @GetMapping("count")
    public ResponseEntity<Long> countTotalCourses(){
        return ResponseEntity.ok(courseService.countAvailableCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<StudentResponseDto>> getAllStudentsOfCourse(@PathVariable long id){
        return ResponseEntity.ok(courseService.getAllStudentsOfCourse(id));
    }
}
