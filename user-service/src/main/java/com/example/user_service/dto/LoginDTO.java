package com.example.user_service.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private long id;
    private String name;
    private String email;
    private String password;
    private int age;
}
