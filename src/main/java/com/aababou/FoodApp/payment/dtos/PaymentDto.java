package com.aababou.FoodApp.payment.dtos;

import com.aababou.FoodApp.auth_users.dtos.UserDto;
import com.aababou.FoodApp.enums.PaymentGateway;
import com.aababou.FoodApp.enums.PaymentStatus;
import com.aababou.FoodApp.order.dtos.OrderDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/*
author otman
    */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentDto {

    private Long id;


    private Long orderId;

    private BigDecimal amount;

    private PaymentStatus PaymentStatus;

    private String transactionId;

    private PaymentGateway paymentGateway;

    private String failureReasons;
    private boolean success;

    private LocalDateTime paymentDate;

    private OrderDto order;
    private UserDto user;
}
