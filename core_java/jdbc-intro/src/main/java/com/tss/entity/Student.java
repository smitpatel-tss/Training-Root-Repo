package com.tss.entity;

public class Student {
    private int id;
    private int enrollNumber;
    private String name;
    private int age;
    private int address_id;

    public Student(int id,int enrollNumber, String name, int age,int address_id) {
        this.id=id;
        this.enrollNumber = enrollNumber;
        this.name = name;
        this.age = age;
        this.address_id = address_id;
    }
    public Student(int enrollNumber, String name, int age,int address_id) {

        this.enrollNumber = enrollNumber;
        this.name = name;
        this.age = age;
        this.address_id = address_id;
    }

    public int getId() {
        return id;
    }

    public int getEnrollNumber() {
        return enrollNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getAddress_id() {
        return address_id;
    }

    @Override
    public String toString() {
        return String.format("\nstudent_id: %-3d | enrollNumber: %-10s | name: %-15s | age: %-3d | address_id: %-3d",
                id, enrollNumber, name, age, address_id);
    }
}
