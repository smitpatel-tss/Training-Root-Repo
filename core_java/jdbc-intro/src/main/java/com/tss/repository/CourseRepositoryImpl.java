package com.tss.repository;

import com.tss.config.DBConnection;
import com.tss.entity.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryImpl implements CourseRepository{
    Connection connection= DBConnection.connect();

    @Override
    public List<Course> getAllCourses() {
        List<Course> courses=new ArrayList<>();

        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("SELECT * FROM course");

            while (resultSet.next()){
                courses.add(
                        new Course(
                                resultSet.getInt("course_id"),
                                resultSet.getString("course_name"),
                                resultSet.getDouble("fees")
                                )
                );
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return courses;
    }

    @Override
    public List<Course> getCoursesWithStudentId(int id) {
        List<Course> courses=new ArrayList<>();

        try{
            String sql="SELECT c.* FROM course c join enrollment e USING(course_id) WHERE e.student_id="+id;
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery(sql);

            while (resultSet.next()){
                courses.add(
                        new Course(
                                resultSet.getInt("course_id"),
                                resultSet.getString("course_name"),
                                resultSet.getDouble("fees")
                        ));
            }
            return courses;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return courses;
    }

    @Override
    public void insertCourse(Course course) {
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(
                    "INSERT INTO course(course_name,fees) VALUES(?,?)"
            );
            preparedStatement.setString(1,course.getCourseName());
            preparedStatement.setDouble(2,course.getCourseFees());

            preparedStatement.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
