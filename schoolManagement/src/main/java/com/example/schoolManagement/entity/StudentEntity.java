package com.example.schoolManagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "students_details")
@Data
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String firstName;
    private String lastName;
    private String section;
    private Long phone;
    private String address;
    private String className;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}