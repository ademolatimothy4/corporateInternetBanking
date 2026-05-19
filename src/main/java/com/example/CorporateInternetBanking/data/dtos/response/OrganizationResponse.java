package com.example.CorporateInternetBanking.data.dtos.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizationResponse {
    private String id;
    private String name;
    private String email;
    private String status;
}