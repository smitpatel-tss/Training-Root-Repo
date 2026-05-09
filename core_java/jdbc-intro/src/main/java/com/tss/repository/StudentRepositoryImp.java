package com.tss.repository;

import com.tss.config.DBConnection;
import com.tss.entity.Address;
import com.tss.entity.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImp implements StudentRepository{
    Connection connection= DBConnection.connect();
    @Override
    public List<Student> getStudents() {
        List<Student> students=new ArrayList<>();

        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("SELECT * FROM students");

            while(resultSet.next()){
                students.add(new Student(
                        resultSet.getInt("student_id"),
                        resultSet.getInt("roll_number"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getInt("address_id")
                        )
                );
            }
            return students;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return students;
    }

    public void insertStudent(Student student){
        try{
            PreparedStatement statement=connection.prepareStatement(
                    "INSERT INTO students(roll_number,age,name,address_id) VALUES (?,?,?,?)"
            );
            statement.setInt(1,student.getEnrollNumber());
            statement.setInt(2,student.getAge());
            statement.setString(3,student.getName());
            statement.setInt(4,student.getAddress_id());

            statement.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void assignCourse(int studentId,int courseId){
        try {
            PreparedStatement statement=connection.prepareStatement(
                    "INSERT INTO enrollment(student_id,course_id) VALUES(?,?)"
            );
            statement.setInt(1,studentId);
            statement.setInt(2,courseId);

            statement.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Student> getStudentsOfCourse(int courseId){
        List<Student> students=new ArrayList<>();

        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("SELECT s.* FROM students s JOIN enrollment USING (student_id) WHERE course_id="+courseId);

            while(resultSet.next()){
                students.add(new Student(
                                resultSet.getInt("student_id"),
                                resultSet.getInt("roll_number"),
                                resultSet.getString("name"),
                                resultSet.getInt("age"),
                                resultSet.getInt("address_id")
                        )
                );
            }
            return students;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return students;
    }
}
