package com.example.user_service.serviceImpl;

import com.example.user_service.dto.LoginDTO;
import com.example.user_service.entity.User;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.request.LoginRequest;
import com.example.user_service.request.RegisterUserRequest;
import com.example.user_service.service.LoginService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {

    private static final Logger log = LoggerFactory.getLogger(LoginServiceImpl.class);
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper mapper;

    @Override
    public List<LoginDTO> getAllUsers() {
        return userRepository.findAll().stream().map(
                user -> mapper.convertValue(user, LoginDTO.class)
        ).collect(Collectors.toList());
    }

    @Override
    public LoginDTO getUserById(long id) {
        try {
            User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found!"));
            return mapper.convertValue(user, LoginDTO.class);
        }catch (Exception e){
            log.error("Error while getting user by id : {}", e.getMessage());
            return null;
        }
    }

    @Override
    public LoginDTO registerUser(RegisterUserRequest registerUserRequest) {
        User user = mapper.convertValue(registerUserRequest, User.class);
        User savedUser = userRepository.save(user);
        return mapper.convertValue(savedUser, LoginDTO.class);
    }

    @Override
    public String login(LoginRequest loginRequest) {
        Optional<User> isUserPresent = userRepository.findByEmail(loginRequest.getEmail());
        if(isUserPresent.isPresent()){
            if(isUserPresent.get().getPassword().equals(loginRequest.getPassword())){
                return "Login Successful!";
            }else {
                return "You have entered wrong password!";
            }
        }else {
            return "User does not exists!";
        }
    }
}
