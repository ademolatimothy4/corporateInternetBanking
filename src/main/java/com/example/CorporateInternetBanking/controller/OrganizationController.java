package com.example.CorporateInternetBanking.controller;

import com.example.CorporateInternetBanking.data.dtos.request.OrganizationRegisterRequest;
import com.example.CorporateInternetBanking.data.dtos.response.OrganizationResponse;
import com.example.CorporateInternetBanking.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/organizations")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @PostMapping("/register")
    public OrganizationResponse register(@RequestBody OrganizationRegisterRequest request) throws Exception {
        return organizationService.register(request);
    }

    @PatchMapping("/{id}/approve")
    public OrganizationResponse approve(@PathVariable String id) throws Exception {
        return organizationService.approveOrganization(id);
    }

    @PatchMapping("/{id}/reject")
    public OrganizationResponse reject(@PathVariable String id) throws Exception {
        return organizationService.rejectOrganization(id);
    }
}