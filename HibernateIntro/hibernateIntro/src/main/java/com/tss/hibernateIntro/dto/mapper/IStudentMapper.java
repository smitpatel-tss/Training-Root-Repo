package com.tss.hibernateIntro.dto.mapper;

import com.tss.hibernateIntro.dto.request.StudentRequestDto;
import com.tss.hibernateIntro.dto.response.StudentResponseDto;
import com.tss.hibernateIntro.entity.Student;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface IStudentMapper {
    StudentResponseDto toResponse(Student student);
    Student toEntity(StudentRequestDto requestDto);
}
