package com.aababou.FoodApp.menu.entity;

import com.aababou.FoodApp.category.entity.Category;
import com.aababou.FoodApp.order.entity.OrderItem;
import com.aababou.FoodApp.review.entity.Review;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/*
author otman
    */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "menus")
@Builder
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;
    private String description;

    private BigDecimal price;
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "menu" , cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

    @OneToMany(mappedBy = "menu" , cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews;

}
