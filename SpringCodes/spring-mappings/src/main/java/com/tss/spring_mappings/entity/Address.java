package com.tss.spring_mappings.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "address")
public class Address {

    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long addressId;
    @Column
    private String city;
    @Column
    private String state;
    @Column
    private Integer pincode;

    @OneToOne(mappedBy = "address")
    private Student student;

}
