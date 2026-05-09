package com.tss.studentapp.service;

import com.tss.studentapp.dto.StudentRequest;
import com.tss.studentapp.entity.Student;
import com.tss.studentapp.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void saveStudent(StudentRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCountry(request.getCountry());
        student.setGender(request.getGender());
        student.setHobbies(request.getHobbies());

        repository.save(student);
    }

    public List<Student> getAllStudents(){
        List<Student> students=repository.findAll();

        return students;
    }
}