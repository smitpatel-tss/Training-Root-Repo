package com.tss.hibernateIntro.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Table(name="tss_students")
@Entity
@RequiredArgsConstructor
@Data
public class Student {

    @Column(name = "student_id")
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    @Column(name="enrollment", nullable = false, unique = true)
    private int enrollNumber;
    @Column(name = "name" , nullable = false)
    private String name;
    @Column(name = "age")
    private int age;

    @Override
    public String toString() {
        return String.format("\nstudent_id: %-3d | enrollNumber: %-10s | name: %-15s | age: %-3d",
                id, enrollNumber, name, age);
    }
}