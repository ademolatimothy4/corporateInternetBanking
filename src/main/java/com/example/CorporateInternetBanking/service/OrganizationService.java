package com.example.CorporateInternetBanking.service;

import com.example.CorporateInternetBanking.data.dtos.request.OrganizationRegisterRequest;
import com.example.CorporateInternetBanking.data.dtos.response.OrganizationResponse;

public interface OrganizationService {

    OrganizationResponse register(OrganizationRegisterRequest request) throws Exception;

    OrganizationResponse approveOrganization(String organizationId) throws Exception;

    OrganizationResponse rejectOrganization(String organizationId) throws Exception;
}