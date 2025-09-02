package com.aababou.FoodApp.cart.repositories;

import com.aababou.FoodApp.cart.entity.Cart;
import com.aababou.FoodApp.cart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
author otman
    */

public interface CartItemRepository extends JpaRepository<CartItem, Long> {



}
