package com.example.CorporateInternetBanking.data.dtos.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AuthResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String role;
    private String token;
}
