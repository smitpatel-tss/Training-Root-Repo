package com.tss.oop;

public class Box {
    private double height;
    private double width;
    private double depth;

    public Box(){
        height=0;
        width=0;
        depth=0;
    }
    public Box(double height,double width, double depth){
        this.height=height;
        this.width=width;
        this.depth=depth;
    }

    public void printBox(){
        System.out.println("Height: "+this.height);
        System.out.println("Width: "+this.width);
        System.out.println("Depth: "+this.depth);
    }

    public double getHeight(){
        return this.height;
    }
    public double getWidth(){
        return this.width;
    }
    public double getDepth(){
        return this.depth;
    }

    public void setHeight(double height){
        this.height=height;
    }
    public void setWidth(double width) {
        this.width = width;
    }
    public void setDepth(double depth){
        this.depth=depth;
    }

    public double calculateVolume(){
        return (this.height*this.width*this.depth);
    }
}
