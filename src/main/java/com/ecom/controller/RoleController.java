package com.ecom.controller;

import com.ecom.entity.RoleEntity;
import com.ecom.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/find")
public class RoleController
{
    @Autowired
    private RoleRepository roledb;


    @GetMapping("/roles")
    public List<RoleEntity> getRoles()
    {
        List<RoleEntity> roles = roledb.findAll();
        return roles;
    }
}
