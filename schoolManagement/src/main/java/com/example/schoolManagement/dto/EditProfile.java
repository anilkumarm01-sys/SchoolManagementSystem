package com.example.schoolManagement.dto;

import lombok.Data;

@Data
public class EditProfile {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Long phone;
    private String address;
    private String className;
    private String section;

}
