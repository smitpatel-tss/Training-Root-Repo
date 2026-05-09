package com.experiment.demo.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="person")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private long id;
    @Column(name="age")
    private int age;
    @Column(name = "gender")
    private String gender;
    @Column(name = "daily_social_media_hours")
    private double daily_social_media_hours;


}
