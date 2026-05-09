package com.tss.service;

import com.tss.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getStudents();
    void insertStudent(int roll_number,int age,String name,int address_id);
    void assignCourse(int studentId,int courseId);
    List<Student> getStudentsOfCourse(int courseId);
}
