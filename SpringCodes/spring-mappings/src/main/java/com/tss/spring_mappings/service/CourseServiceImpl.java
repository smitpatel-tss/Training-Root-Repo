package com.tss.spring_mappings.service;

import com.tss.spring_mappings.dto.CourseCreateRequestDto;
import com.tss.spring_mappings.dto.CourseResponseDto;
import com.tss.spring_mappings.dto.InstructorAssignmentDto;
import com.tss.spring_mappings.dto.StudentResponseDto;
import com.tss.spring_mappings.entity.Course;
import com.tss.spring_mappings.entity.Instructor;
import com.tss.spring_mappings.entity.Student;
import com.tss.spring_mappings.mapper.CourseMapper;
import com.tss.spring_mappings.mapper.IStudentMapper;
import com.tss.spring_mappings.repository.CourseRepository;
import com.tss.spring_mappings.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{
    @Autowired
    private CourseRepository repository;
    @Autowired
    private CourseMapper mapper;
    @Autowired
    private InstructorRepository instructorRepository;
    @Autowired
    private IStudentMapper studentMapper;

    @Override
    public CourseResponseDto addNewCourse(CourseCreateRequestDto requestDto) {
        return mapper.toResponse(repository.save(mapper.toEntity(requestDto)));
    }

    @Override
    public List<CourseResponseDto> getAllCourses() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public CourseResponseDto assignInstructor(InstructorAssignmentDto instructorAssignmentDto) {
        Instructor instructor=instructorRepository.getReferenceById(instructorAssignmentDto.getInstructorId());

        if(instructor==null){
            throw new RuntimeException("Instructor Not Found");
        }

        Course course=repository.getReferenceById(instructorAssignmentDto.getCourseId());

        if(course==null){
            throw new RuntimeException("Course Not Found");
        }
        course.setInstructor(instructor);
        instructor.getCourses().add(course);

        return mapper.toResponse(repository.save(course));
    }

    @Override
    public Long countAvailableCourses() {
        return repository.countAvailableCourses();
    }

    public List<StudentResponseDto> getAllStudentsOfCourse(long id){
        List<Student> students=repository.getStudentsOfCourses(id);

        return students.stream().map(studentMapper::toResponseStudent).toList();
    }

}
