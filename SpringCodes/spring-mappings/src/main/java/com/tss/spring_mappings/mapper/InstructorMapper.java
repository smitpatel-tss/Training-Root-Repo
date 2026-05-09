package com.tss.spring_mappings.mapper;

import com.tss.spring_mappings.dto.InstructorCreateRequestDto;
import com.tss.spring_mappings.dto.InstructorResponseDto;
import com.tss.spring_mappings.entity.Instructor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InstructorMapper {

    Instructor toEntity(InstructorCreateRequestDto dto);

    InstructorResponseDto toResponse(Instructor instructor);
}