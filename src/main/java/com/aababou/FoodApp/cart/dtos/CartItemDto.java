package com.aababou.FoodApp.cart.dtos;

import com.aababou.FoodApp.menu.dtos.MenuDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/*
author otman
    */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CartItemDto {

    private Long id;
    private MenuDto menu;
    private int quantity;
    private BigDecimal pricePerUnit;
    private BigDecimal subtotal;
    

}
