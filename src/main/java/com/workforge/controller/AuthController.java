package com.workforge.controller;

import com.workforge.constants.AppConstants;
import com.workforge.dto.request.LoginRequest;
import com.workforge.dto.request.UserRequest;
import com.workforge.dto.response.ApiResponse;
import com.workforge.dto.response.AuthResponse;
import com.workforge.entity.Role;
import com.workforge.entity.User;
import com.workforge.exception.CustomException;
import com.workforge.repository.UserRepository;
import com.workforge.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AppConstants.API_BASE + "/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody LoginRequest request) {
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new CustomException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new CustomException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        AuthResponse data = new AuthResponse(
                "Bearer",
                token,
                86400,
                user.getRole().name()
        );
        return new ApiResponse<>(true, "Login successful", data);
    }

    @PostMapping("/register-admin")
    public ApiResponse<Void> registerAdmin(@RequestBody UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new CustomException("Email already registered");
        }

        User admin = new User();
        admin.setName(request.getName());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole(Role.ADMIN);
        userRepository.save(admin);

        return new ApiResponse<>(true, "Admin created successfully");
    }

    @PostMapping("/register-user")
    public ApiResponse<Void> registerUser(@RequestBody UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new CustomException("Email already registered");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);

        return new ApiResponse<>(true, "User created successfully");
    }

    @GetMapping("/health")
    public ApiResponse<Void> health() {
        return new ApiResponse<>(true, "Auth module is running");
    }
}
