package com.example.CorporateInternetBanking.controller;

import com.example.CorporateInternetBanking.data.dtos.request.LoginRequest;
import com.example.CorporateInternetBanking.data.dtos.request.RegisterRequest;
import com.example.CorporateInternetBanking.data.dtos.response.AuthResponse;
import com.example.CorporateInternetBanking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) throws Exception {
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) throws Exception {
        return userService.login(request);
    }
}