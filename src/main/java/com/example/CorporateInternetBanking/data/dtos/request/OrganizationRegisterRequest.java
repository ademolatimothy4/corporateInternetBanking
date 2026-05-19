package com.example.CorporateInternetBanking.data.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizationRegisterRequest {

    private String organizationName;
    private String organizationEmail;

    private String adminFirstName;
    private String adminLastName;
    private String adminEmail;
    private String adminPassword;
}