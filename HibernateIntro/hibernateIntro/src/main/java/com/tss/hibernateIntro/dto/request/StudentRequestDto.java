package com.tss.hibernateIntro.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class StudentRequestDto {

    @NotBlank(message = "Name Can not be Blank")
    private String name;
    @NotNull(message = "Enrollment Can not be null")
    private int enrollNumber;
    @Positive(message = "Age Must be positive")
    private int age;

    public StudentRequestDto(String name, int enrollNumber, int age) {
        this.name = name;
        this.enrollNumber = enrollNumber;
        this.age = age;
    }
}
