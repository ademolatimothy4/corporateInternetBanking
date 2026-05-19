package com.example.CorporateInternetBanking.data.repository;

import com.example.CorporateInternetBanking.data.model.Organization;
import com.example.CorporateInternetBanking.data.model.Role;
import com.example.CorporateInternetBanking.data.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.lang.ScopedValue;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    Optional<User> findByOrganizationAndRole(Organization organization, Role role);
}