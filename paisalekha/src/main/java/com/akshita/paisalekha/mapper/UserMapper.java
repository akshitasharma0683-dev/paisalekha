
package com.akshita.paisalekha.mapper;

import org.springframework.stereotype.Component;

import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.dto.user.UserResponse;
import com.akshita.paisalekha.dto.user.LoginUserResponseDTO;
import com.akshita.paisalekha.dto.user.RegisterRequest;
@Component
public class UserMapper {

    public User toEntity(RegisterRequest request) {

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return user;
    }

    public  UserResponse toResponse(User user) {

        UserResponse response = new UserResponse();

        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }

    public  LoginUserResponseDTO toLoginResponse(String token) {

    LoginUserResponseDTO response = new LoginUserResponseDTO();

    response.setToken(token);

    return response;
}

  
}
