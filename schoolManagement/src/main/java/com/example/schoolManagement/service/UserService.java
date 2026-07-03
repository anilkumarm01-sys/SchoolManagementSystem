package com.example.schoolManagement.service;

import com.example.schoolManagement.dto.LoginDto;
import com.example.schoolManagement.dto.StudentDto;
import com.example.schoolManagement.entity.StudentEntity;
import com.example.schoolManagement.entity.UserEntity;
import com.example.schoolManagement.enums.Role;
import com.example.schoolManagement.repository.StudentRepository;
import com.example.schoolManagement.repository.UserRepository;
import com.example.schoolManagement.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String registerStudent(StudentDto dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        UserEntity user = new UserEntity();
        user.setName(dto.getFirstName() + " " + dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.STUDENT);

        UserEntity savedUser = userRepository.save(user);

        StudentEntity student = new StudentEntity();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhone(dto.getPhone());
        student.setAddress(dto.getAddress());
        student.setClassName(dto.getClassName());
        student.setSection(dto.getSection());
        student.setUser(savedUser);

        studentRepository.save(student);

        return "Student registered successfully";
    }

    public String login(LoginDto dto) {

        UserEntity user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }
}