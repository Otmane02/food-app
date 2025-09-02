package com.aababou.FoodApp.roles.services;

import com.aababou.FoodApp.exceptions.BadRequestException;
import com.aababou.FoodApp.exceptions.NotFoundException;
import com.aababou.FoodApp.response.Response;
import com.aababou.FoodApp.roles.dtos.RolesDto;
import com.aababou.FoodApp.roles.entity.Role;
import com.aababou.FoodApp.roles.repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;

    @Override
    public Response<RolesDto> createRole(RolesDto rolesDto) {
        Role role = modelMapper.map(rolesDto,Role.class);
        Role savedRole = roleRepository.save(role);

        return Response.<RolesDto>builder()
                .statusCode(HttpStatus.CREATED.value())
                .message("Role created successfully")
                .data(modelMapper.map(savedRole,RolesDto.class))
                .build();
    }

    @Override
    public Response<RolesDto> updateRole(RolesDto rolesDto) {
       Role existingRole = roleRepository.findById(rolesDto.getId())
               .orElseThrow(() -> new NotFoundException("Role not found"));

       if(roleRepository.findById(rolesDto.getId()).isPresent()){
           throw new BadRequestException("Role already exists");
       }
       existingRole.setName(rolesDto.getName());
       Role updatedRole = roleRepository.save(existingRole);

       return Response.<RolesDto>builder()
               .statusCode(HttpStatus.ACCEPTED.value())
               .message("role updated succesfly")
               .data(modelMapper.map(updatedRole,RolesDto.class))
               .build();

    }

    @Override
    public Response<List<RolesDto>> getRoles() {
        List<Role> roles = roleRepository.findAll();
        List<RolesDto> rolesDtos = roles.stream()
                .map(role -> modelMapper.map(role, RolesDto.class))
                .toList();

        return Response.<List<RolesDto>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Roles retrieved successfully")
                .data(rolesDtos)
                .build();

    }



    @Override
    public Response<?> deleteRole(Long id) {
       if(!roleRepository.existsById(id)){
           throw new NotFoundException("Role not found");
       }

       roleRepository.deleteById(id);

       return Response.builder()
                .statusCode(HttpStatus.OK.value())
                .message("Roles deleted successfully")
                .build();

    }
}
