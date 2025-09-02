package com.aababou.FoodApp.auth_users.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/*
author otman
    */
@Data
public class RegisterRequest {

    @NotBlank(message = "name is Required")
    private String name;

    @NotBlank(message = "name is Required")
    @Email(message = "invalid format Email")
    private String email;

    @NotBlank(message = "name is Required")
    @Size(min =8 ,message = "le mot de passe doit contenir plus de 8 caracteres")
    private String password;

    @NotBlank(message = "Address is Required")
    private String address;

    @NotBlank(message = "PhoneNumber is Required")
    private String phoneNumber;

    private List<String> roles;


}
