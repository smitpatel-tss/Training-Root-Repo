package com.tss.spring_mappings.dto;

import com.tss.spring_mappings.entity.Address;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class StudentRequestDto {
    private Integer rollNumber;
    private String name;
}
