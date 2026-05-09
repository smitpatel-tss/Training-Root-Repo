package com.tss.inheritance;

class A{
    private int a,b;
    A(){
        System.out.println("Default of A");
    }
    A(int a,int b){
        this.a=a;
        this.b=b;
        System.out.println("Params. of A");
    }
}

class B extends A{
    private int c,d;
    B(){
        System.out.println("Default of B");
    }
    B(int c, int d){
        super(0,0);
        this.c=c;
        this.d=d;
        System.out.println("Param. of B");
    }
}

public class MainClass {
    public static void main(String[] args) {
        B objB=new B(12,15);
    }
}
