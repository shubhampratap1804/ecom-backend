package com.example.user_service.service;

import com.example.user_service.dto.LoginDTO;
import com.example.user_service.request.LoginRequest;
import com.example.user_service.request.RegisterUserRequest;

import java.util.List;

public interface LoginService {
    List<LoginDTO> getAllUsers();
    LoginDTO getUserById(long id);
    LoginDTO registerUser(RegisterUserRequest registerUserRequest);
    String login(LoginRequest loginRequest);
}
