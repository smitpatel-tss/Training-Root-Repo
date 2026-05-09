package com.tss.spring.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Harddisk {


    private int capacity;

    public Harddisk(@Value("256") int capacity) {
        System.out.println("Parameterized Constructor of Harddisk called");
        this.capacity = capacity;
    }


    public int getCapacity() {
        System.out.println("getCapacity() method called");
        return capacity;
    }

    public void setCapacity(int capacity) {
        System.out.println("setCapacity() method called");
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        System.out.println("toString() method called in Harddisk");
        return "Harddisk{" +
                "capacity=" + capacity +
                '}';
    }
}