package com.aababou.FoodApp.auth_users.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/*
author otman
    */
@Data
public class LoginRequest {

    @NotBlank(message = "Email is Required ")
    @Email(message = "invalid email Format")
    private String email;

    @NotBlank(message = "Password is Required")
    private String password;
}
