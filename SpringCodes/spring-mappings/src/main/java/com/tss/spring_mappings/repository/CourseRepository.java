package com.tss.spring_mappings.repository;

import com.tss.spring_mappings.entity.Course;
import com.tss.spring_mappings.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course,Long> {

    @Query(value = "SELECT COUNT(c) FROM Course c")
    Long countAvailableCourses();

    @Query(value = "SELECT s FROM Course c JOIN c.students s WHERE c.id = :id")
    List<Student> getStudentsOfCourses(@Param("id") Long id);
}
