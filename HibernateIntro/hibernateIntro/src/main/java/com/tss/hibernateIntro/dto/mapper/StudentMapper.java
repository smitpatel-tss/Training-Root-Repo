package com.tss.hibernateIntro.dto.mapper;

import com.tss.hibernateIntro.dto.request.StudentRequestDto;
import com.tss.hibernateIntro.dto.response.StudentResponseDto;
import com.tss.hibernateIntro.entity.Student;

public class StudentMapper {
    public static Student StudentRequestDtoToStudent(StudentRequestDto requestDto){
        Student student=new Student();

        student.setName(requestDto.getName());
        student.setAge(requestDto.getAge());
        student.setEnrollNumber(requestDto.getEnrollNumber());

        return student;
    }

    public static StudentResponseDto studentToStudentResponseDto(Student student){
        StudentResponseDto responseDto=new StudentResponseDto();

        responseDto.setName(student.getName());
        responseDto.setId(student.getId());
        responseDto.setEnrollNumber(student.getEnrollNumber());

        return responseDto;
    }
}
