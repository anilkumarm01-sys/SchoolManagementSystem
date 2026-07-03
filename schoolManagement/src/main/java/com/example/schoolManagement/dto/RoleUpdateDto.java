package com.example.schoolManagement.dto;

import com.example.schoolManagement.enums.Role;
import lombok.Data;

@Data
public class RoleUpdateDto {

    private Long userId;
    private Role role;
}
