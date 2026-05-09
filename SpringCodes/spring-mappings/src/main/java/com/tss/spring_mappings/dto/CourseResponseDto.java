package com.tss.spring_mappings.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CourseResponseDto {
    private Long courseId;
    private String courseName;
    private Integer duration;
    private Double fees;
    private InstructorResponseDto instructor;
}