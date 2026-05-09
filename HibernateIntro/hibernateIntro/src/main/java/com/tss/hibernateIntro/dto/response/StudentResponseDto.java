package com.tss.hibernateIntro.dto.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class StudentResponseDto {
    private int id;
    private String name;
    private int enrollNumber;

    public StudentResponseDto(int id, String name, int enrollNumber) {
        this.id = id;
        this.name = name;
        this.enrollNumber = enrollNumber;
    }
}
