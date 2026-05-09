package com.tss.AccountManagement.mapper;

import com.tss.AccountManagement.Model.Account;
import com.tss.AccountManagement.Dto.CreateAccountRequestDto;
import com.tss.AccountManagement.Dto.AccountResponseDto;

public class AccountMapper {

    public static Account toEntity(CreateAccountRequestDto request) {

        Account account = new Account();
        account.setName(request.getName());
        account.setBalance(request.getBalance());
        account.setEmail(request.getEmail());
        account.setMobileNumber(request.getMobileNumber());

        return account;
    }

    public static AccountResponseDto toResponse(Account account) {

        AccountResponseDto response = new AccountResponseDto();
        response.setAccountNumber(account.getAccountNumber());
        response.setName(account.getName());
        response.setBalance(account.getBalance());
        response.setEmail(account.getEmail());
        response.setMobileNumber(account.getMobileNumber());

        return response;
    }
}