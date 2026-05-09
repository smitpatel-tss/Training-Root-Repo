package com.tss.AccountManagement.Service;

import com.tss.AccountManagement.Dto.CreateAccountRequestDto;
import com.tss.AccountManagement.Dto.AccountResponseDto;
import com.tss.AccountManagement.exception.InsufficientBalanceException;
import com.tss.AccountManagement.exception.ResourceNotFoundException;
import com.tss.AccountManagement.mapper.AccountMapper;
import com.tss.AccountManagement.Model.Account;
import com.tss.AccountManagement.Repository.AccountRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    private static final Logger logger= LoggerFactory.getLogger(AccountService.class);


    public AccountResponseDto createAccount(CreateAccountRequestDto request) {

        Account account = AccountMapper.toEntity(request);
        account.setAccountNumber(generateAccountNumber());
        Account savedAccount = accountRepository.save(account);

        logger.info("Account Created");

        return AccountMapper.toResponse(savedAccount);
    }

    public Page<AccountResponseDto> getAllAccounts(Integer pageNo, Integer size) throws ResourceNotFoundException {

        Pageable pageable = PageRequest.of(pageNo, size);

        Page<Account> response = accountRepository.findAll(pageable);

        if (response == null) {
            throw new ResourceNotFoundException("Accounts","Any");
        }

        logger.info("Returned All Accounts");

        return response.map(AccountMapper::toResponse);
    }


    public AccountResponseDto getAccountByNumber(Long accountNumber) throws ResourceNotFoundException {

        Account account = accountRepository.findByAccountNumber(accountNumber).orElse(null);

        if (account == null) {
            throw new ResourceNotFoundException("Account", accountNumber);
        }

        logger.info("Returned Account with acc. No. : "+accountNumber);

        return AccountMapper.toResponse(account);
    }


    public void deleteAccount(Long accountNumber) throws ResourceNotFoundException {

        Account account = accountRepository.findByAccountNumber(accountNumber).orElse(null);

        if (account == null) {
            throw new ResourceNotFoundException("Account", accountNumber);
        }

        accountRepository.delete(account);

        logger.info("Account Deleted with acc. No. : "+accountNumber);
    }


    public AccountResponseDto updateContact(Long accountNumber, String email, String mobileNumber) throws ResourceNotFoundException {

        Account account = accountRepository.findByAccountNumber(accountNumber).orElse(null);

        if (account == null) {
            throw new ResourceNotFoundException("Account", accountNumber);
        }

        account.setEmail(email);
        account.setMobileNumber(mobileNumber);
        Account updatedAccount = accountRepository.save(account);

        logger.info("Account Updated");

        return AccountMapper.toResponse(updatedAccount);
    }

    public AccountResponseDto credit(Long accountNumber, double amount) throws ResourceNotFoundException {

        Account account = accountRepository.findByAccountNumber(accountNumber).orElse(null);

        if (account == null) {
            throw new ResourceNotFoundException("Account", accountNumber);
        }

        account.setBalance(account.getBalance() + amount);
        Account updatedAccount = accountRepository.save(account);

        logger.info(amount +" Credited From account: "+accountNumber);

        return AccountMapper.toResponse(updatedAccount);
    }

    public AccountResponseDto debit(Long accountNumber, double amount) throws ResourceNotFoundException, InsufficientBalanceException {

        Account account = accountRepository.findByAccountNumber(accountNumber).orElse(null);

        if (account == null) {
            throw new ResourceNotFoundException("Account", accountNumber);
        }

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException();
        }

        account.setBalance(account.getBalance() - amount);
        Account updatedAccount = accountRepository.save(account);

        logger.info(amount +" Debited From account: "+accountNumber);

        return AccountMapper.toResponse(updatedAccount);
    }

    private Long generateAccountNumber() {

        Long accountNumber;
        Random random = new Random();

        do {
            accountNumber = 1000000000L + random.nextInt(900000000);
        }
        while (accountRepository.findByAccountNumber(accountNumber).isPresent());

        return accountNumber;
    }
}