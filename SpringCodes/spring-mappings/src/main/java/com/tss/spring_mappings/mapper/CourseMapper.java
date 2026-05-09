package com.tss.spring_mappings.mapper;

import com.tss.spring_mappings.dto.CourseCreateRequestDto;
import com.tss.spring_mappings.dto.CourseResponseDto;
import com.tss.spring_mappings.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = InstructorMapper.class)
public interface CourseMapper {

    Course toEntity(CourseCreateRequestDto dto);

    CourseResponseDto toResponse(Course course);
}