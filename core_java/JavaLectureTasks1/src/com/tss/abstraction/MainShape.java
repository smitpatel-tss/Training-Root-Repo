package com.tss.abstraction;

public class MainShape {
    public static void main(String[] args) {
        Shape shape1=new Rectangle(20,30);
        Shape shape2=new Square();

        System.out.println("Area Of Rectangle: "+shape1.area());
        System.out.println("Area of Square: "+shape2.area());
    }
}
