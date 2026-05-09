package com.tss.streams;

public class Account {
    private long accountNumber;
    private String name;
    private double balance;

    public Account(long accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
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

    public String toString(){
        return "Account Number: "+accountNumber+"\nName: "+name+"\nBalance: "+balance;
    }
}
