package com.tss.spring_mappings.service;

import com.tss.spring_mappings.dto.*;
import com.tss.spring_mappings.entity.Student;

import java.util.List;

public interface StudentService {
    StudentResponseDto addNewStudent(StudentCreateRequestDto requestDto);
    List<StudentResponseDto> getAllStudents();
    AddressResponseDto getAddressOfStudent(long studentId);
    AddressResponseDto updateAddress(long id, AddressRequestDto addressRequestDto);
    CourseResponseDto assignCourseToStudent(long studentId, long courseId);
    List<CourseResponseDto> coursesOfStudent(long studentId);
    CourseResponseDto updateCourse(long studentId, long currentCourseId, long newCourseId);
}
