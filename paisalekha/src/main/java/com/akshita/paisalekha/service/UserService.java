package com.akshita.paisalekha.service;

import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.dto.user.LoginUserRequestDTO;
import com.akshita.paisalekha.dto.user.LoginUserResponseDTO;
import com.akshita.paisalekha.dto.user.RegisterRequest;
import com.akshita.paisalekha.dto.user.UpdateUserRequestDTO;
import com.akshita.paisalekha.dto.user.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterRequest request);

    User getUserByUsername(String username);

    User getUserById(Long userId);

    //void deleteUser(String username);

    LoginUserResponseDTO loginUser(LoginUserRequestDTO request);

    User findByUsername(String username);
    
    UserResponse updateUser(String username, UpdateUserRequestDTO request);
}