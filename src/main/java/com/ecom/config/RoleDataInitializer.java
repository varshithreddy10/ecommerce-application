package com.ecom.config;


import com.ecom.entity.RoleEntity;

import com.ecom.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoleDataInitializer implements CommandLineRunner
{

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        List<String> defaultRoles = List.of(
                RoleConstants.ROLE_ADMIN,
                RoleConstants.ROLE_USER,
                RoleConstants.ROLE_SELLER
        );

        for (String roleName : defaultRoles) {
            if (!roleRepository.existsByName(roleName)) {
                RoleEntity role = new RoleEntity();
                role.setName(roleName);
                roleRepository.save(role);
                System.out.println("✅ Added role: " + roleName);
            }
        }
    }
}
