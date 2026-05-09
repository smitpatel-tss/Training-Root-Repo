package com.tss.spring_mappings.repository;

import com.tss.spring_mappings.entity.Course;
import com.tss.spring_mappings.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {

    @Query(value = "SELECT c FROM Course c JOIN c.students s WHERE s.id = :id")
    List<Course> getCourseOfStudent(@Param("id") Long id);
}
