package com.aababou.FoodApp.order.dtos;

import com.aababou.FoodApp.menu.dtos.MenuDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;

/*
author otman
    */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderDto {

    private Long id;
    private int quantity;
    private Long menuId;
    private MenuDto menu;
    private BigDecimal pricePerUnit;
    private BigDecimal subtotal;

}
