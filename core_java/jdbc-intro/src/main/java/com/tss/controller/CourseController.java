package com.tss.controller;

import com.tss.entity.Course;
import com.tss.service.CourseService;
import com.tss.service.CourseServiceImpl;
import com.tss.utils.Validate;

import java.util.List;

public class CourseController {
    private CourseService courseService;
    public CourseController(){
        courseService=new CourseServiceImpl();
    }
    public void printAllCourses(){
        List<Course> courses=courseService.getAllCourses();

        System.out.println("COURSES:");
        for(Course course:courses){
            System.out.println(course);
        }
    }

    public void printCourseForStudent(){
        try{
            System.out.print("Enter Student Id: ");
            int studentId=Validate.validatePositiveInt();
            List<Course> courses=courseService.getCoursesWithStudentId(studentId);

            System.out.println("COURSES:");
            for(Course course:courses){
                System.out.println(course);
            }
        } catch (Exception e) {
            System.out.println("Invalid Credentials!");
        }
    }

    public void insertCourse(){
        System.out.println("ADDING NEW COURSE:");
        System.out.print("Course Name: ");
        String courseName= Validate.validateCharOnlyString();
        System.out.print("Enter Fees: ");
        double fees=Validate.validatePositiveDouble();

        courseService.insertCourse(courseName,fees);
        System.out.println("Course Added Successfully...");
    }
}
