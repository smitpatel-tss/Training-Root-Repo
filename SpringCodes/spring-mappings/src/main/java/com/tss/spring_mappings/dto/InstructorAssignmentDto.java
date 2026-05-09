package com.tss.spring_mappings.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class InstructorAssignmentDto {
    private Long instructorId;
    private Long courseId;
}
