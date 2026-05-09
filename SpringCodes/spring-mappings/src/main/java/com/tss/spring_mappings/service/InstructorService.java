package com.tss.spring_mappings.service;

import com.tss.spring_mappings.dto.CourseResponseDto;
import com.tss.spring_mappings.dto.InstructorCreateRequestDto;
import com.tss.spring_mappings.dto.InstructorResponseDto;

import java.util.List;

public interface InstructorService {
    InstructorResponseDto addNewInstructor(InstructorCreateRequestDto requestDto);
    List<InstructorResponseDto> getALlInstructors();
    List<CourseResponseDto> getAllCoursesOfInstructor(Long instructorId);
    List<InstructorResponseDto> getAllInstructorsNameStartingWith(String chars);
}
