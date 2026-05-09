package com.tss.spring_mappings.service;

import com.tss.spring_mappings.dto.*;
import com.tss.spring_mappings.entity.Course;

import java.util.List;

public interface CourseService {
    CourseResponseDto addNewCourse(CourseCreateRequestDto requestDto);
    List<CourseResponseDto> getAllCourses();
    CourseResponseDto assignInstructor(InstructorAssignmentDto instructorAssignmentDto);
    Long countAvailableCourses();
    List<StudentResponseDto> getAllStudentsOfCourse(long id);
}
