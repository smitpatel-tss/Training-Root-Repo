package com.tss.streams;

import java.util.ArrayList;
import java.util.List;

public class MainAccount {
    public static void main(String[] args) {
        List<Account> accounts=new ArrayList<>();

        accounts.add(new Account(123,"Smit",15500));
        accounts.add(new Account(420,"Jotaniga Dave",15500));
        accounts.add(new Account(300,"Tipu Sultan",4000));
        accounts.add(new Account(100,"Trump",1500000));
        accounts.add(new Account(999,"TSS",0));


        System.out.println("Account with Minimum Balance: ");
        System.out.println(accounts.stream().min((account1, account2)-> (int) (account1.getBalance()-account2.getBalance())).get());
        System.out.println("\nAccount with Maximum Balance: ");

        System.out.println(accounts.stream().max((account1, account2)-> (int) (account1.getBalance()-account2.getBalance())).get());

        System.out.println("\nNames length > 6 :");

        accounts.stream().filter(account -> account.getName().length()>6).forEach(account -> System.out.println(account.getName()));

        System.out.println("\nTOTAL BALANCE OF ALL: ");
        System.out.println(accounts.stream().map(Account::getBalance).reduce(0.0,(num1,num2)->num1+num2));
    }
}
