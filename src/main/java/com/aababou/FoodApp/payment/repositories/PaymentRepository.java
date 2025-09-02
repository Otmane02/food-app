package com.aababou.FoodApp.payment.repositories;

/*
author otman
    */

import com.aababou.FoodApp.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
