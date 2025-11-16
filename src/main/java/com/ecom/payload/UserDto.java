package com.ecom.payload;

import com.ecom.entity.Address;
import com.ecom.entity.RoleEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
public class UserDto
{
    private Long userId;
    private String userName;
    private String email;
    private Set<RoleEntity> roles;
    private List<Address> addresses = new ArrayList<>();
}
