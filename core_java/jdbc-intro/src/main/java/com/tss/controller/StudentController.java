package com.tss.controller;

import com.tss.entity.Address;
import com.tss.entity.Course;
import com.tss.entity.Student;
import com.tss.service.AddressService;
import com.tss.service.AddressServiceImpl;
import com.tss.service.StudentService;
import com.tss.service.StudentServiceImpl;
import com.tss.utils.Validate;

import java.sql.SQLException;
import java.util.List;

public class StudentController {
    private StudentService studentService;
    private AddressService addressService;
    private CourseController courseController;

    public StudentController(){
        studentService =new StudentServiceImpl();
        addressService=new AddressServiceImpl();
        courseController=new CourseController();
    }
    public void printAllStudents(){
        List<Student> studentList= studentService.getStudents();

        System.out.println("ALL STUDENTS:");
        for(Student student:studentList){
            System.out.println(student);
            System.out.println(addressService.getAddressById(student.getAddress_id()));
        }
    }

    public void insertStudent(){
        System.out.println("---INSERTING NEW STUDENT---");

        System.out.print("Roll Number  :");
        int roll_number=Validate.validatePositiveInt();

        System.out.print("Age          :");
        int age=Validate.validatePositiveInt();

        System.out.print("Name         :");
        String name=Validate.validateCharOnlyString();

        System.out.print("City         :");
        String city=Validate.validateCharOnlyString();

        System.out.print("State        :");
        String state=Validate.validateCharOnlyString();
        System.out.print("PinCode No.  :");
        String pinCode=Validate.validateCharAndNumberOnlyString(); //BACKLOG-----------------

        try{
            int addressId=addressService.insertAddress(city,state,pinCode);
            studentService.insertStudent(roll_number,age,name,addressId);
            System.out.println("New Student Added...");
        } catch (Exception e) {
            System.out.println("Operation Failed!");
        }
    }

    public void assignCourse(){

        System.out.println("STUDENTS:");
        printAllStudents();
        System.out.print("Student Id: ");

        int studentId= Validate.validatePositiveInt();

        courseController.printAllCourses();
        System.out.println("COURSES:");
        System.out.print("Course Id: ");
        int courseId=Validate.validatePositiveInt();

        try{
            studentService.assignCourse(studentId,courseId);
            System.out.println("Course Assigned Successfully...");
        }catch (Exception e){
            System.out.println("Course Assignment Failed!");
        }
    }

    public void printAllStudentOfCourse(){
        try{
            System.out.println("Enter Course Id: ");
            int courseId=Validate.validatePositiveInt();
            List<Student> students=studentService.getStudentsOfCourse(courseId);

            System.out.println("STUDENTS:");
            for(Student student:students){
                System.out.println(student);
            }
        } catch (Exception e) {
            System.out.println("Invalid Credentials!");
        }
    }


}
