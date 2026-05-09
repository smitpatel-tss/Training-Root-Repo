package com.tss.abstraction;

import java.util.Scanner;

public class Square extends Shape{
    static Scanner scanner=new Scanner(System.in);
    public int area(){
        System.out.println("Enter length of Square:");
        int a=scanner.nextInt();
        return a*a;
    }
}
