package com.tss.service;

import com.tss.entity.Course;
import com.tss.repository.CourseRepository;
import com.tss.repository.CourseRepositoryImpl;

import java.util.List;

public class CourseServiceImpl implements CourseService{
    private CourseRepository courseRepository;
    public CourseServiceImpl(){
        courseRepository=new CourseRepositoryImpl();
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.getAllCourses();
    }

    @Override
    public List<Course> getCoursesWithStudentId(int id) {
        return courseRepository.getCoursesWithStudentId(id);
    }

    @Override
    public void insertCourse(String name, double fees) {
        courseRepository.insertCourse(new Course(fees,name));
    }
}
