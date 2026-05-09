package com.tss.abstraction;

import java.util.Scanner;

public class Rectangle extends Shape{

    int length;
    int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int area(){

        return this.length*this.width;
    }
}
