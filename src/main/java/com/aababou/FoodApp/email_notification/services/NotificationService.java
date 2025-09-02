package com.aababou.FoodApp.email_notification.services;

/*
author otman
    */

import com.aababou.FoodApp.email_notification.dtos.NotificationDto;

public interface NotificationService {
    public void sendEmail(NotificationDto notificationdto);
}
