package com.tss.oop;

public class Account {
    private int id;
    private long accountNumber;
    private String name;
    private double balance;
    private AccountTypes typeOfAccount;
    private static int numOfAccounts;

    public Account(int id, long accountNumber, String name, double balance, AccountTypes typeOfAccount) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.typeOfAccount=typeOfAccount;
        numOfAccounts++;
    }

    public Account(){
        this(0,0,"NA",0,null);
    }

    public int getId() {
        return id;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public AccountTypes getAccountType() {
        return typeOfAccount;
    }

    public static int getNumOfAccounts() {
        return numOfAccounts;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        this.typeOfAccount = typeOfAccount;
    }

    public static void setNumOfAccounts(int numOfAccounts) {
        Account.numOfAccounts = numOfAccounts;
    }
}
