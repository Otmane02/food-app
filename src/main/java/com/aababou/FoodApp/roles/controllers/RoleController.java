package com.aababou.FoodApp.roles.controllers;

import com.aababou.FoodApp.response.Response;
import com.aababou.FoodApp.roles.dtos.RolesDto;
import com.aababou.FoodApp.roles.services.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
author otman
    */
@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<Response<RolesDto>> createRole(@RequestBody  @Valid RolesDto rolesDto) {
            return ResponseEntity.ok(roleService.createRole(rolesDto));
    }

    @PutMapping
    public ResponseEntity<Response<RolesDto>> updateRole(@RequestBody  @Valid RolesDto rolesDto) {
        return ResponseEntity.ok(roleService.updateRole(rolesDto));
    }

    @GetMapping
    public ResponseEntity<Response<List<RolesDto>>> getAllRoles() {
        return ResponseEntity.ok(roleService.getRoles());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<?>> deleteRole(@PathVariable Long id) {
        return ResponseEntity.ok(roleService.deleteRole(id));
    }

}
