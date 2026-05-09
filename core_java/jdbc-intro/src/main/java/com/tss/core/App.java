package com.tss.core;

import com.tss.controller.CourseController;
import com.tss.controller.StudentController;
import com.tss.utils.Validate;

public class App {
    private CourseController courseController;
    private StudentController studentController;

    public App() {
        courseController = new CourseController();
        studentController = new StudentController();
    }

    public void start() {

        while (true) {
            menuDisplay();
            System.out.print("Choose Option: ");
            int choice = Validate.validateIntLimit(7);
            switch (choice) {
                case 1 -> studentController.insertStudent();
                case 2 -> courseController.insertCourse();
                case 3 -> studentController.assignCourse();
                case 4 -> studentController.printAllStudents();
                case 5 -> courseController.printAllCourses();
                case 6 -> studentController.printAllStudentOfCourse();
                case 7 -> courseController.printCourseForStudent();
                case 8 -> {
                    System.out.println("Exiting...");
                    return;
                }
            }
        }
    }

    public void menuDisplay() {
        System.out.println("---------- MAIN MENU ----------");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Assign Course to Student");
        System.out.println("4. Read all Students");
        System.out.println("5. Read all Courses");
        System.out.println("6. Read Student of Particular Course");
        System.out.println("7. Read courses of Particular Student");
        System.out.println("0. Exit");
    }

}
