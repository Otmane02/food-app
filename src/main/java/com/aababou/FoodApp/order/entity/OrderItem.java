package com.aababou.FoodApp.order.entity;

import com.aababou.FoodApp.menu.entity.Menu;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/*
author otman
    */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "order_items")
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @ManyToOne()
    @JoinColumn(name = "order_id")
    private Order order ;

    @ManyToOne()
    @JoinColumn(name = "menu_id")
    private Menu menu ;

    private int quantity ;

    private BigDecimal pricePerUnit ;

    private BigDecimal subtotal;

}
