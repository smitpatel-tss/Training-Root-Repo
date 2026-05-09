package com.tss.entity;

public class Course {
    private int courseId;
    private String courseName;
    private double courseFees;

    public Course(int courseId, String courseName, double courseFees) {
        this.courseName = courseName;
        this.courseFees = courseFees;
        this.courseId = courseId;
    }

    public Course(double courseFees, String courseName) {
        this.courseFees = courseFees;
        this.courseName = courseName;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getCourseFees() {
        return courseFees;
    }

    @Override
    public String toString() {
        return String.format("course_id: %-3d | courseName: %-15s | courseFees: %-8.2f",
                courseId, courseName, courseFees);
    }
}
