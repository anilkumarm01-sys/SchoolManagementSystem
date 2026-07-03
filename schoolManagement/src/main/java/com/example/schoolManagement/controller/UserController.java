package com.example.schoolManagement.controller;

import com.example.schoolManagement.dto.LoginDto;
import com.example.schoolManagement.dto.StudentDto;
import com.example.schoolManagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register/student")
    public String registerStudent(@RequestBody StudentDto dto) {
        return userService.registerStudent(dto);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto dto) {
        return userService.login(dto);
    }
}