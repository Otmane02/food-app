package com.aababou.FoodApp.roles.services;

import com.aababou.FoodApp.response.Response;
import com.aababou.FoodApp.roles.dtos.RolesDto;
import com.aababou.FoodApp.roles.entity.Role;

import java.util.List;

/*
author otman
    */
public interface RoleService {

    Response<RolesDto> createRole(RolesDto rolesDto);

    Response<RolesDto> updateRole(RolesDto rolesDto);

    Response<List<RolesDto>> getRoles();

    Response<?> deleteRole(Long id);

}
