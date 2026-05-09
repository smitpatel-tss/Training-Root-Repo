package com.tss.spring_mappings.service;

import com.tss.spring_mappings.dto.CourseResponseDto;
import com.tss.spring_mappings.dto.InstructorCreateRequestDto;
import com.tss.spring_mappings.dto.InstructorResponseDto;
import com.tss.spring_mappings.entity.Course;
import com.tss.spring_mappings.entity.Instructor;
import com.tss.spring_mappings.mapper.CourseMapper;
import com.tss.spring_mappings.mapper.InstructorMapper;
import com.tss.spring_mappings.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class InstructorServiceImpl implements InstructorService{
    @Autowired
    private InstructorRepository repository;
    @Autowired
    private InstructorMapper mapper;

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public InstructorResponseDto addNewInstructor(InstructorCreateRequestDto requestDto) {
        return mapper.toResponse(repository.save(mapper.toEntity(requestDto)));
    }

    @Override
    public List<InstructorResponseDto> getALlInstructors() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public List<CourseResponseDto> getAllCoursesOfInstructor(Long instructorId) {
        List<Course> courses=repository.findCoursesOfInstructor(instructorId);

        List<CourseResponseDto> responseDtos= courses.stream().map(courseMapper::toResponse).toList();

        return responseDtos;
    }

    public List<InstructorResponseDto> getAllInstructorsNameStartingWith(String chars){
        List<Instructor> instructors = repository.findByNameStartingWith(chars);

        return instructors.stream().map(mapper::toResponse).toList();
    }
}
