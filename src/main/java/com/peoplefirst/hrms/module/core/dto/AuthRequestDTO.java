package com.peoplefirst.hrms.module.core.dto;

import lombok.Data;

@Data
public class AuthRequestDTO {
    private String username;
    private String password;
}