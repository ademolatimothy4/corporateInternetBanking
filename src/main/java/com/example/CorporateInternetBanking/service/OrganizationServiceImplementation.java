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

        if (organizationRepository.existsByEmail(request.getOrganizationEmail())) {
            throw new Exception("Organization with this email already exists");
        }

        if (userRepository.existsByEmail(request.getAdminEmail())) {
            throw new Exception("User with this email already exists");
        }


        Organization organization = new Organization();
        organization.setId(UUID.randomUUID().toString());
        organization.setName(request.getOrganizationName());
        organization.setEmail(request.getOrganizationEmail());
        organization.setStatus(OrganizationStatus.PENDING);

        Organization savedOrganization = organizationRepository.save(organization);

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


        return mapToResponse(savedOrganization);
    }

    @Override
    public OrganizationResponse approveOrganization(String organizationId) throws Exception {

        // find organization
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new Exception("Organization not found"));

        // activate organization
        organization.setStatus(OrganizationStatus.ACTIVE);
        Organization savedOrganization = organizationRepository.save(organization);

        // activate the admin user of organization
        User admin = userRepository.findByOrganizationAndRole(organization, Role.ADMIN)
                .orElseThrow(() -> new Exception("Admin user not found"));

        admin.setStatus(UserStatus.ACTIVE);
        userRepository.save(admin);

        return mapToResponse(savedOrganization);
    }

    @Override
    public OrganizationResponse rejectOrganization(String organizationId) throws Exception {

        // find organization
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new Exception("Organization not found"));

        // reject organization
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