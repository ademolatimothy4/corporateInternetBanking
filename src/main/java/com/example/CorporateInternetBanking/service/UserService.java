package com.example.CorporateInternetBanking.service;

import com.example.CorporateInternetBanking.data.dtos.request.LoginRequest;
import com.example.CorporateInternetBanking.data.dtos.request.RegisterRequest;
import com.example.CorporateInternetBanking.data.dtos.response.AuthResponse;

public interface UserService {
AuthResponse register (RegisterRequest request) throws Exception;
AuthResponse login (LoginRequest request) throws Exception;
 }
