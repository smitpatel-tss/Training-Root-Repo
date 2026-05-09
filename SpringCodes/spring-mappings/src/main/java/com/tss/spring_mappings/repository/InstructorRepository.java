package com.tss.spring_mappings.repository;

import com.tss.spring_mappings.entity.Course;
import com.tss.spring_mappings.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InstructorRepository extends JpaRepository<Instructor,Long> {

    @Query("SELECT c FROM Instructor i JOIN i.courses c WHERE i.instructorId = :instructorId")
    List<Course> findCoursesOfInstructor(Long instructorId);

    List<Instructor> findByNameStartingWith(String chars);

}
