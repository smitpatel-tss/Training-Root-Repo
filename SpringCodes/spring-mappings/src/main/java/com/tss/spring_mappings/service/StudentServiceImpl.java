package com.tss.spring_mappings.service;

import com.tss.spring_mappings.dto.*;
import com.tss.spring_mappings.entity.Course;
import com.tss.spring_mappings.entity.Student;
import com.tss.spring_mappings.mapper.CourseMapper;
import com.tss.spring_mappings.mapper.IStudentMapper;
import com.tss.spring_mappings.repository.CourseRepository;
import com.tss.spring_mappings.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private IStudentMapper mapper;

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public StudentResponseDto addNewStudent(StudentCreateRequestDto requestDto) {
        return mapper.toResponseStudent(repository.save(mapper.toEntityStudent(requestDto)));
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return repository.findAll().stream().map(mapper::toResponseStudent).toList();
    }

    @Override
    public AddressResponseDto getAddressOfStudent(long studentId) {
        Student student = repository.getReferenceById(studentId);

        return mapper.toResponseAddress(student.getAddress());
    }

    public AddressResponseDto updateAddress(long id,AddressRequestDto addressRequestDto) {
        Student student = repository.getReferenceById(id);

        student.setAddress(mapper.toEntityAddress(addressRequestDto));

        repository.save(student);

        return mapper.toResponseAddress(student.getAddress());
    }

    @Override
    public CourseResponseDto assignCourseToStudent(long studentId, long courseId) {
        Student student=repository.getReferenceById(studentId);

        if(student==null){
            throw new RuntimeException("Student Not Found");
        }

        Course course=courseRepository.getReferenceById(courseId);

        if(course==null){
            throw new RuntimeException("Course Not Found");
        }
        List<Course> courses=student.getCourses();
        courses.add(course);

        student.setCourses(courses);
        course.getStudents().add(student);
        repository.save(student);

        return courseMapper.toResponse(course);
    }

    @Override
    public List<CourseResponseDto> coursesOfStudent(long studentId) {
        List<Course> courses= repository.getCourseOfStudent(studentId);

        return courses.stream().map(courseMapper::toResponse).toList();
    }

    @Override
    public CourseResponseDto updateCourse(long studentId, long currentCourseId, long newCourseId) {
        Student student=repository.getReferenceById(studentId);
        if(student==null){
            throw new RuntimeException("Student Not Found");
        }

        List<Course> courses=repository.getCourseOfStudent(studentId);

        Course currentCourse=courseRepository.getReferenceById(currentCourseId);
        if(courses.contains(currentCourse)){
            Course newCourse=courseRepository.getReferenceById(newCourseId);
            if(newCourse==null){
                throw new RuntimeException("Course Not Found");
            }
            courses.remove(currentCourse);
            courses.add(newCourse);
            return courseMapper.toResponse(newCourse);
        }
        throw new RuntimeException("Course Not Found");
    }


}
