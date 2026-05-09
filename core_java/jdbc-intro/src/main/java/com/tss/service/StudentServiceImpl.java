package com.tss.service;

import com.tss.entity.Student;
import com.tss.repository.StudentRepository;
import com.tss.repository.StudentRepositoryImp;

import java.util.List;

public class StudentServiceImpl implements StudentService{
    private StudentRepository studentRepository;
    public StudentServiceImpl(){
        studentRepository=new StudentRepositoryImp();

    }
    @Override
    public List<Student> getStudents() {
        return studentRepository.getStudents();
    }

    @Override
    public void insertStudent(int roll_number,int age,String name,int address_id) {
        studentRepository.insertStudent(new Student(roll_number,name,age,address_id));
    }

    @Override
    public void assignCourse(int studentId, int courseId) {
        studentRepository.assignCourse(studentId,courseId);
    }

    @Override
    public List<Student> getStudentsOfCourse(int courseId) {
        return studentRepository.getStudentsOfCourse(courseId);
    }
}
