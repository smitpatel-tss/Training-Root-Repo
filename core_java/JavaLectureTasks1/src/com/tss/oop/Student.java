package com.tss.oop;

public class Student {
    private int id;
    private String name;
    private String course;
    private double feesPaid;
    private double totalFees;

    public Student(){
        id=0;
        name="";
        course="";
        feesPaid=0;
        totalFees=50000;
    }
    public Student(int id, String name,String course,double feesPaid, double totalFees){
        this.id=id;
        this.name=name;
        this.course=course;
        this.feesPaid=feesPaid;
        this.totalFees=totalFees;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFeesPaid() {
        return feesPaid;
    }

    public void setFeesPaid(double feesPaid) {
        this.feesPaid = feesPaid;
    }

    public double getTotalFees() {
        return totalFees;
    }

    public void setTotalFees(double totalFees) {
        this.totalFees = totalFees;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void payFees(double amount){
        this.feesPaid+=amount;
    }

    public double getPendingFees(){
        return (this.totalFees-this.feesPaid);
    }

    public void displayProfile(){
        System.out.println("Student ID: "+this.id);
        System.out.println("Student Name: "+this.name);
        System.out.println("Course Name: "+this.course);
        System.out.println("Fees Paid: Rs. "+this.feesPaid);
        System.out.println("Total Fees: Rs. "+this.totalFees);
    }
}
