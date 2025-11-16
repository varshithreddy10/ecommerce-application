package com.ecom.springsecurity.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserTokenResponse
{
    private Long id;
    private String username;
    private List<String> roles;
    private String jwtToken;

}
