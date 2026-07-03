package com.example.schoolManagement.controller;

import com.example.schoolManagement.dto.ChangePasswordDto;
import com.example.schoolManagement.dto.EditProfile;
import com.example.schoolManagement.dto.StudentDashboardDto;
import com.example.schoolManagement.dto.StudentDto;
import com.example.schoolManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/profile")
    public StudentDto getProfile(Authentication authentication) {
        return studentService.getProfile(authentication.getName());
    }

    @GetMapping("/dashboard")
    public StudentDashboardDto dashboard(Authentication authentication) {

        String email = authentication.getName();

        return studentService.getDashboard(email);
    }

    @PutMapping("/change-password")
    public String changePassword(@RequestBody ChangePasswordDto dto,
                                 Authentication authentication) {//recv email from the authentication object

        return studentService.changePassword(authentication.getName(), dto);
    }

    @PutMapping("/edit-profile")
    public  String editProfile(@RequestBody EditProfile dto, Authentication authentication) {
        return studentService.editProfile(authentication.getName(), dto);

    }

}