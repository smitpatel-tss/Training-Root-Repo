package com.tss.spring_mappings.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class InstructorResponseDto {
    private Long instructorId;
    private String name;
    private String qualification;
}