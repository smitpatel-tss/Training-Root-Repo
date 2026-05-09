package com.tss.AccountManagement.Dto;

import lombok.Data;

@Data
public class AccountResponseDto {

    private Long accountNumber;
    private String name;
    private double balance;
    private String email;
    private String mobileNumber;
}