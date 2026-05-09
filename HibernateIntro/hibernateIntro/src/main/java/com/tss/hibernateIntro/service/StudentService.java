package com.tss.hibernateIntro.service;

import com.tss.hibernateIntro.dto.request.StudentRequestDto;
import com.tss.hibernateIntro.dto.response.StudentResponseDto;
import com.tss.hibernateIntro.entity.Student;
import com.tss.hibernateIntro.exception.ResourceNotFoundException;
import com.tss.hibernateIntro.exception.StudentException;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {
    StudentResponseDto addStudent(StudentRequestDto studentRequestDto);
    Page<StudentResponseDto> getAllStudents(Integer pageNo, Integer size) throws ResourceNotFoundException;
    void removeStudent(int id);
    StudentResponseDto getStudentWithId(int id) throws StudentException, ResourceNotFoundException;
    StudentResponseDto updateStudent(int id, StudentRequestDto studentRequestDto);
    List<StudentResponseDto> findByName(String name);
}
