package com.tss.spring.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Computer {

    private String name;
    private Harddisk harddisk;

    public Computer(@Value("Dell") String name, Harddisk harddisk) {
        System.out.println("Parameterized Constructor of Computer called");
        this.name = name;
        this.harddisk = harddisk;
    }

    public String getName() {
        System.out.println("getName() method called");
        return name;
    }

    public void setName(String name) {
        System.out.println("setName() method called");
        this.name = name;
    }

    public Harddisk getHarddisk() {
        System.out.println("getHarddisk() method called");
        return harddisk;
    }

    public void setHarddisk(Harddisk harddisk) {
        System.out.println("setHarddisk() method called");
        this.harddisk = harddisk;
    }

    @Override
    public String toString() {
        System.out.println("toString() method called from Computer");
        return "Computer{" +
                "name='" + name + '\'' +
                ", harddisk=" + harddisk +
                '}';
    }
}