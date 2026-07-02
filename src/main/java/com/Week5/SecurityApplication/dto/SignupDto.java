package com.Week5.SecurityApplication.dto;


import com.Week5.SecurityApplication.entities.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignupDto {

    private String email;
    private String password;
    private String name;
    private Set<Role> roles;
}
