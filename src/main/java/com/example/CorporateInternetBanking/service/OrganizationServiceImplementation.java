package com.example.CorporateInternetBanking.service;

import com.example.CorporateInternetBanking.data.dtos.request.OrganizationRegisterRequest;
import com.example.CorporateInternetBanking.data.dtos.response.OrganizationResponse;
import com.example.CorporateInternetBanking.data.model.*;
import com.example.CorporateInternetBanking.data.repository.OrganizationRepository;
import com.example.CorporateInternetBanking.data.repository.UserRepository;
import com.example.CorporateInternetBanking.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrganizationServiceImplementation implements OrganizationService {

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public OrganizationResponse register(OrganizationRegisterRequest request) throws Exception {

        // Step 1: check if organization email already exists
        if (organizationRepository.existsByEmail(request.getOrganizationEmail())) {
            throw new Exception("Organization with this email already exists");
        }

        // Step 2: check if admin email already exists
        if (userRepository.existsByEmail(request.getAdminEmail())) {
            throw new Exception("User with this email already exists");
        }

        // Step 3: create and save the organization
        Organization organization = new Organization();
        organization.setId(UUID.randomUUID().toString());
        organization.setName(request.getOrganizationName());
        organization.setEmail(request.getOrganizationEmail());
        organization.setStatus(OrganizationStatus.PENDING);

        Organization savedOrganization = organizationRepository.save(organization);

        // Step 4: create the admin user for this organization
        User admin = new User();
        admin.setId(UUID.randomUUID().toString());
        admin.setFirstName(request.getAdminFirstName());
        admin.setLastName(request.getAdminLastName());
        admin.setEmail(request.getAdminEmail());
        admin.setPassword(passwordEncoder.encode(request.getAdminPassword()));
        admin.setRole(Role.ADMIN);
        admin.setStatus(UserStatus.INACTIVE);
        admin.setOrganization(savedOrganization);

        userRepository.save(admin);

        // Step 5: return organization response
        return mapToResponse(savedOrganization);
    }

    @Override
    public OrganizationResponse approveOrganization(String organizationId) throws Exception {

        // Step 1: find the organization
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new Exception("Organization not found"));

        // Step 2: activate the organization
        organization.setStatus(OrganizationStatus.ACTIVE);
        Organization savedOrganization = organizationRepository.save(organization);

        // Step 3: activate the admin user of this organization
        User admin = userRepository.findByOrganizationAndRole(organization, Role.ADMIN)
                .orElseThrow(() -> new Exception("Admin user not found"));

        admin.setStatus(UserStatus.ACTIVE);
        userRepository.save(admin);

        return mapToResponse(savedOrganization);
    }

    @Override
    public OrganizationResponse rejectOrganization(String organizationId) throws Exception {

        // Step 1: find the organization
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new Exception("Organization not found"));

        // Step 2: reject the organization
        organization.setStatus(OrganizationStatus.REJECTED);
        Organization savedOrganization = organizationRepository.save(organization);

        return mapToResponse(savedOrganization);
    }

    private OrganizationResponse mapToResponse(Organization organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setId(organization.getId());
        response.setName(organization.getName());
        response.setEmail(organization.getEmail());
        response.setStatus(organization.getStatus().name());
        return response;
    }
}