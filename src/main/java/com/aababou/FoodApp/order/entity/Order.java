package com.aababou.FoodApp.order.entity;

import com.aababou.FoodApp.auth_users.entity.User;
import com.aababou.FoodApp.enums.OrderStatus;
import com.aababou.FoodApp.enums.PaymentStatus;
import com.aababou.FoodApp.payment.entity.Payment;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/*
author otman
    */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "orders")
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @OneToOne(mappedBy = "order")
    private Payment payment;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    private List<OrderItem> oderItems;

    private LocalDateTime  orderDate;

    private BigDecimal totalAmount;




}
