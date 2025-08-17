package com.example.user_service.controller;

import com.example.user_service.dto.LoginDTO;
import com.example.user_service.request.LoginRequest;
import com.example.user_service.request.RegisterUserRequest;
import com.example.user_service.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private LoginService loginService;

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getUserById(@PathVariable long id) {
        try {
            LoginDTO loginDTO = loginService.getUserById(id);
            return ResponseEntity.ok(loginDTO);
        }catch (Exception e){
            log.error("Error while getting user by id :{}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllRegisteredUsers(){
        try {
            List<LoginDTO> allUsers = loginService.getAllUsers();
            return ResponseEntity.ok(allUsers);
        }catch (Exception e){
            log.error("Error while getting all registered users: {} ", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserRequest request){
        try{
            LoginDTO loginDTO = loginService.registerUser(request);
            return ResponseEntity.ok(loginDTO);
        }catch (Exception e){
            log.error("Error while registering new user : {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        try {
            String loginResponse = loginService.login(loginRequest);
            return ResponseEntity.ok(loginResponse);
        }catch (Exception e){
            log.info("Error while login {} ", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}

