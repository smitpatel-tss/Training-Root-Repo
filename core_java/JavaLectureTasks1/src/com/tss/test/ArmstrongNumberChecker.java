package com.tss.test;

import java.util.Scanner;

public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the number : ");
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        while(temp!=0){
            int n1=temp%10;
            sum=sum+(n1*n1*n1);
            temp=temp/10;
        }
        if(sum==n){
            System.out.println(n+" is an Armstrong number");
        }
        else{
            System.out.println(n+" is not an Armstrong number");

        }
    }
}
