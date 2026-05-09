package com.tss.test;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n=sc.nextInt();

        int temp=n;
        int i=0;
        while(temp!=0){
            i=i*10;
            i=i+temp%10;
            temp=temp/10;
        }
        if(n==i){
            System.out.println(n+" is a Palindrome");
        }
        else{
            System.out.println(n+" is not a Palindrome");
        }
    }
}
