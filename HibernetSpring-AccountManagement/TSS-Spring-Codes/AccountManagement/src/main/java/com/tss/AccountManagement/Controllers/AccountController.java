package com.tss.AccountManagement.Controllers;

import com.tss.AccountManagement.Dto.AccountResponseDto;
import com.tss.AccountManagement.Dto.CreateAccountRequestDto;
import com.tss.AccountManagement.Service.AccountService;

import com.tss.AccountManagement.exception.InsufficientBalanceException;
import com.tss.AccountManagement.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    private static final Logger logger= LoggerFactory.getLogger(AccountController.class);



    @PostMapping
    public AccountResponseDto createAccount(@Valid @RequestBody CreateAccountRequestDto request) {

        logger.info("Account Created");

        return accountService.createAccount(request);
    }

    @GetMapping
    public Page<AccountResponseDto> getAllAccounts(
            @RequestParam(defaultValue = "0") Integer pageNo,
            @RequestParam(defaultValue = "3") Integer size
    ) throws ResourceNotFoundException {
        logger.info("Returned All Accounts");

        return accountService.getAllAccounts(pageNo, size);
    }

    @GetMapping("/{accountNumber}")
    public AccountResponseDto getAccount(@PathVariable Long accountNumber) throws ResourceNotFoundException {

        logger.info("Returned Account with acc. No. : "+accountNumber);

        return accountService.getAccountByNumber(accountNumber);
    }

    @DeleteMapping("/{accountNumber}")
    public String deleteAccount(@PathVariable Long accountNumber) throws ResourceNotFoundException {
        accountService.deleteAccount(accountNumber);

        logger.info("Account Deleted with acc. No. : "+accountNumber);

        return "Account deleted successfully";
    }

    @PutMapping("/update/{accountNumber}")
    public AccountResponseDto updateContact(@PathVariable Long accountNumber, @RequestParam String email, @RequestParam String mobileNumber) throws ResourceNotFoundException {

        logger.info("Account Updated");

        return accountService.updateContact(accountNumber, email, mobileNumber);
    }

    @PostMapping("/credit/{accountNumber}")
    public AccountResponseDto credit(@PathVariable Long accountNumber, @RequestParam double amount) throws ResourceNotFoundException {

        logger.info(amount +" Credited From account: "+accountNumber);

        return accountService.credit(accountNumber, amount);
    }

    @PostMapping("/debit/{accountNumber}")
    public AccountResponseDto debit(@PathVariable Long accountNumber, @RequestParam double amount) throws InsufficientBalanceException, ResourceNotFoundException {

        logger.info(amount +" Debited From account: "+accountNumber);

        return accountService.debit(accountNumber, amount);
    }
}