package com.aababou.FoodApp.cart.repositories;

import com.aababou.FoodApp.cart.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
author otman
    */

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser_id(Long userId);

}
