package com.akshita.paisalekha.service.impl;

import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.Repository.UserRepository;
import com.akshita.paisalekha.dto.user.LoginUserRequestDTO;
import com.akshita.paisalekha.dto.user.LoginUserResponseDTO;
import com.akshita.paisalekha.dto.user.RegisterRequest;
import com.akshita.paisalekha.dto.user.UserResponse;
import com.akshita.paisalekha.service.CategoryService;
import com.akshita.paisalekha.service.UserService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.akshita.paisalekha.exception.ResourceNotFoundException;
import com.akshita.paisalekha.mapper.UserMapper;
import com.akshita.paisalekha.config.JwtUtil;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final JwtUtil jwtUtil;
    private final CategoryService categoryService;
    private final PasswordEncoder passwordEncoder;
    
    public UserServiceImpl(
            UserRepository userRepository,
            UserMapper mapper,
            JwtUtil jwtUtil,
            CategoryService categoryService,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.mapper = mapper;
        this.jwtUtil = jwtUtil;
        this.categoryService = categoryService;
        this.passwordEncoder = passwordEncoder;
    }
    
   
    

    @Override
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
               
    }

    @Override
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
    }
    
    @Override
    public void deleteUser(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        userRepository.delete(user);
    }
    
    public UserResponse registerUser(RegisterRequest request) {

        User user =mapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        if (user.getRole() == null) {
            user.setRole("USER");
        }
        User savedUser = userRepository.save(user);

        categoryService.createDefaultCategories(savedUser);

        return mapper.toResponse(savedUser);

    }
    
    @Override
public LoginUserResponseDTO loginUser(LoginUserRequestDTO request) {

    User user = userRepository.findByUsername(request.getUsername());

    if (user == null) {
        throw new ResourceNotFoundException("Invalid username or password");
    }

    if (!passwordEncoder.matches(
            request.getPassword(),
            user.getPassword())) {

        throw new RuntimeException("Invalid username or password");
    }

    String token = jwtUtil.generateToken(user.getUsername());

    return mapper.toLoginResponse(token);
}

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

   
}