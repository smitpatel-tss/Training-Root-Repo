package com.tss.test;

import java.util.Scanner;

public class rideBillCalculator {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.println("Enter your height: ");
        int height=scanner.nextInt();

        if(height<120){
            System.out.println("You Can't Ride!");
            return;
        }

        System.out.println("Enter your age: ");
        int age= scanner.nextInt();
        int totalBill=0;
        if(age<12){
            totalBill=5;
        } else if (age>=12 && age <18) {
            totalBill=7;
        } else if (age >=18 && age<45) {
            totalBill=12;
        }
        System.out.println("Do you want photos? (true/false) :");
         boolean flag=scanner.nextBoolean();

         if(flag){
             totalBill+=3;
         }
        System.out.println("Your total bill is $"+totalBill);
    }
}
