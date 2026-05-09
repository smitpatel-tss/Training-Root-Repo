package com.tss.spring_mappings.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "instructors")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Instructor {

    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long instructorId;
    @Column
    private String name;
    @Column
    private String qualification;

    @OneToMany(mappedBy = "instructor", cascade = {CascadeType.PERSIST,CascadeType.DETACH,CascadeType.MERGE})
    private List<Course> courses;

}
