package com.tss.repository;

import com.tss.entity.Student;

import java.util.List;

public interface StudentRepository {
    List<Student> getStudents();
    void insertStudent(Student student);
    void assignCourse(int studentId,int courseId);
    List<Student> getStudentsOfCourse(int courseId);
}
