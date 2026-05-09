package com.tss.repository;

import com.tss.entity.Course;

import java.util.List;

public interface CourseRepository {
    List<Course> getAllCourses();
    List<Course> getCoursesWithStudentId(int id);
    void insertCourse(Course course);
}
