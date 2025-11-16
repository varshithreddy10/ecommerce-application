package com.ecom.controller;

import com.ecom.entity.UserEntity;
import com.ecom.repositories.UserRepository;
import com.ecom.util.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class UserController
{
    @Autowired
    private UserRepository userrepo;

    @Autowired
    private ModelMapper modelmapper;

    @Autowired
    private AuthUtil authutil ;


    @GetMapping("/allusers")
    public ResponseEntity<List<UserEntity>> getAllUsers()
    {
        List<UserEntity> allusers = userrepo.findAll();

        return new ResponseEntity<>(allusers , HttpStatus.OK);
    }
}
