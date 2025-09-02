package com.aababou.FoodApp.cart.dtos;

import com.aababou.FoodApp.auth_users.entity.User;
import com.aababou.FoodApp.cart.entity.CartItem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/*
author otman
    */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CartDto {
    private Long id;
    private List<CartItemDto> cartItems;
    private Long menuId ;
    private int quantity;
    private BigDecimal totalAmount;


}
