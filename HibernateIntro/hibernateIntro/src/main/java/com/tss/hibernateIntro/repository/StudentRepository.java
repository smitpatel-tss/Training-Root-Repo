package com.tss.hibernateIntro.repository;

import com.tss.hibernateIntro.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    List<Student> getByName(String name);
    Student getStudentById(Integer id);
}
