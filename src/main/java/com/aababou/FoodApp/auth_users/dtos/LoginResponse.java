package com.aababou.FoodApp.auth_users.dtos;

import lombok.Data;

import java.util.List;

/*
author otman
    */
@Data
public class LoginResponse {

    private String token;
    private List<String> roles;

}
