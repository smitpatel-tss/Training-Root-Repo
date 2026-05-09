package com.tss.oop;

import java.util.Scanner;

public class MainAccount {
    static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {
//        Account a1=new Account();
//        Account a2=new Account();
//        System.out.println(Account.getNumOfAccounts());

        System.out.println("Enter type of Account you want to Open:\n 1.Savings 2.Salary 3.Current");

        int choice = scanner.nextInt();
        AccountTypes accType=null;

        switch (choice){
            case 1:
                accType=AccountTypes.SAVINGS;
                break;
            case 2:
                accType=AccountTypes.SALARY;
                break;
            case 3:
                accType=AccountTypes.CURRENT;
                break;
            default:
                System.out.println("ENTER VALID VALUE!");
        }

        Account acc=new Account(100,92834833,"Smit",150,accType);
        System.out.println(Account.getNumOfAccounts());
        System.out.println(acc.getAccountType());

    }
}
