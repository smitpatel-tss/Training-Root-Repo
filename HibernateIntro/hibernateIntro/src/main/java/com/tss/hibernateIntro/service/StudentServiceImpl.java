package com.tss.hibernateIntro.service;

import com.tss.hibernateIntro.dto.mapper.IStudentMapper;
import com.tss.hibernateIntro.dto.request.StudentRequestDto;
import com.tss.hibernateIntro.dto.response.StudentResponseDto;
import com.tss.hibernateIntro.entity.Student;
import com.tss.hibernateIntro.exception.ApplicationException;
import com.tss.hibernateIntro.exception.ResourceNotFoundException;
import com.tss.hibernateIntro.exception.StudentException;
import com.tss.hibernateIntro.repository.StudentRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Data
@Slf4j
public class StudentServiceImpl implements StudentService {
    @Autowired
    private  StudentRepository repo;
    @Autowired
    private  IStudentMapper mapper;

    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);

    public StudentResponseDto addStudent(StudentRequestDto requestDto) {

        logger.info("Student Created");

         return mapper
                 .toResponse(
                     repo.save(
                             mapper.toEntity(requestDto))
         );
    }

    @Override
    public Page<StudentResponseDto> getAllStudents(Integer pageNo, Integer size) throws ResourceNotFoundException {

        Pageable pageable = PageRequest.of(pageNo, size);
        Page<Student> studentPage = repo.findAll(pageable);

        if(studentPage.isEmpty()){
            throw new ResourceNotFoundException("Students","Any Student");
        }

        logger.info("Got all Students");
        return studentPage.map(mapper::toResponse);
    }


    @Override
    public void removeStudent(int id) {

        repo.deleteById(id);

        logger.info("Student Removed");

    }

    public StudentResponseDto getStudentWithId(int id) throws ResourceNotFoundException {
        Student student= repo.findById(id).orElse(null);

        if(student==null){
            throw new ResourceNotFoundException("Balak",id);
        }

        logger.info("Got Student with id: "+id);
        return mapper.toResponse(student);
    }

    @Override
    public StudentResponseDto updateStudent(int id, StudentRequestDto studentRequestDto) {
        Student existing=repo.findById(id).orElse(null);

        if(existing==null){
            return null;
        }


        existing.setEnrollNumber(studentRequestDto.getEnrollNumber());
        existing.setName(studentRequestDto.getName());
        existing.setAge(studentRequestDto.getAge());

        Student student1= repo.save(existing);

        logger.info("Student Updated");

        return mapper.toResponse(student1);
    }

    public List<StudentResponseDto> findByName(String name){
        List<Student> students= repo.getByName(name);
        List<StudentResponseDto> responseDtos=new ArrayList<>();

        for(Student student:students){
            responseDtos.add(mapper.toResponse(student));
        }

        logger.info("Got Student with name: "+name);

        return responseDtos;
    }


}
