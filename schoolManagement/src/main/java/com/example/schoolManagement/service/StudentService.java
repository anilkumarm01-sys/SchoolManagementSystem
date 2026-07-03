package com.example.schoolManagement.service;

import com.example.schoolManagement.dto.ChangePasswordDto;
import com.example.schoolManagement.dto.EditProfile;
import com.example.schoolManagement.dto.StudentDashboardDto;
import com.example.schoolManagement.dto.StudentDto;
import com.example.schoolManagement.entity.StudentEntity;
import com.example.schoolManagement.entity.UserEntity;
import com.example.schoolManagement.repository.StudentRepository;
import com.example.schoolManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;


@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private UserRepository  userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


    public StudentDto getProfile(String email) {

        StudentEntity student = studentRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        StudentDto dto = new StudentDto();
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getUser().getEmail());
        dto.setPhone(student.getPhone());
        dto.setAddress(student.getAddress());
        dto.setClassName(student.getClassName());
        dto.setSection(student.getSection());

        return dto;
    }

    public StudentDashboardDto getDashboard(String email) {

        StudentEntity student = studentRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        StudentDashboardDto dto = new StudentDashboardDto();
        dto.setFirstName(student.getFirstName());
        dto.setEmail(student.getUser().getEmail());
        dto.setPhone(student.getPhone());
        dto.setClassName(student.getClassName());
        dto.setSection(student.getSection());
        dto.setRole(student.getUser().getRole().name());
        return dto;
    }


    public String changePassword(String email, ChangePasswordDto dto) {

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            throw new RuntimeException("New password and confirm password do not match");
        }

        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);

        return "Password changed successfully"+dto;

    }


    public String editProfile(String email, EditProfile dto) {

        StudentEntity student = studentRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhone(dto.getPhone());
        student.setAddress(dto.getAddress());
        student.setClassName(dto.getClassName());
        student.setSection(dto.getSection());

        UserEntity user = student.getUser();
       // user.setEmail(dto.getEmail());

       userRepository.save(user);
        studentRepository.save(student);

        return "Profile updated successfully" + dto;
    }
}