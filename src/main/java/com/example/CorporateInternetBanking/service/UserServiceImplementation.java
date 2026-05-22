package com.example.CorporateInternetBanking.service;

import com.example.CorporateInternetBanking.configuration.JwtUtil;
import com.example.CorporateInternetBanking.data.dtos.request.LoginRequest;
import com.example.CorporateInternetBanking.data.dtos.request.RegisterRequest;
import com.example.CorporateInternetBanking.data.dtos.response.AuthResponse;
import com.example.CorporateInternetBanking.data.model.Role;
import com.example.CorporateInternetBanking.data.model.User;
import com.example.CorporateInternetBanking.data.model.UserStatus;
import com.example.CorporateInternetBanking.data.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserServiceImplementation implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public AuthResponse register(RegisterRequest request) throws Exception {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new Exception("User with this email already exists");
        }
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.MAKER);
        user.setStatus(UserStatus.ACTIVE);

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser, null);
    }


    @Override
    public AuthResponse login(LoginRequest request) throws Exception {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new Exception("Invalid email or password"));

        if (user.getStatus() == UserStatus.INACTIVE) {
            throw new Exception("Account not yet activated. Await Super Admin approval");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new Exception("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return mapToResponse(user, token);
    }

    private AuthResponse mapToResponse(User user, String token) {
        AuthResponse response = new AuthResponse();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());
        response.setToken(token);
        return response;
    }
}
