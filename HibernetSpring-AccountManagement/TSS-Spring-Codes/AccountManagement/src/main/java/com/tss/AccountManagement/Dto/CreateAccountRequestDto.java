package com.tss.AccountManagement.Dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateAccountRequestDto {

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance cannot be negative")
    private Double balance;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Mobile number is required")
    private String mobileNumber;
}