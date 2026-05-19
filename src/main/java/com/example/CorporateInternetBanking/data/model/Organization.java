package com.example.CorporateInternetBanking.data.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "organizations")
@Getter
@Setter
public class Organization {

    @Id
    private String id;

    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private OrganizationStatus status;
}