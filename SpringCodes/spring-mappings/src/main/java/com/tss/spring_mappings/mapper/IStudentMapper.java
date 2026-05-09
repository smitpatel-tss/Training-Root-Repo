package com.tss.spring_mappings.mapper;

import com.tss.spring_mappings.dto.*;
import com.tss.spring_mappings.entity.Address;
import com.tss.spring_mappings.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IStudentMapper {


    @Mapping(source = "address", target = "addressResponseDto")
    StudentResponseDto toResponseStudent(Student student);

    @Mapping(source = "addressRequestDto", target="address")
    Student toEntityStudent(StudentCreateRequestDto studentCreateRequestDto);

    AddressResponseDto toResponseAddress(Address address);

    Student toEntityStudent(StudentRequestDto studentRequestDto);
    Address toEntityAddress(AddressRequestDto dto);
}
