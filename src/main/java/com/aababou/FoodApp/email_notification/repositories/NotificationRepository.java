package com.aababou.FoodApp.email_notification.repositories;

import com.aababou.FoodApp.email_notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

/*
author otman
    */
public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
