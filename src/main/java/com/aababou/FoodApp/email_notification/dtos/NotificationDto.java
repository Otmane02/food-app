package com.aababou.FoodApp.email_notification.dtos;

/*
author otman
    */

import com.aababou.FoodApp.enums.NotifcationType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class NotificationDto {

    private Long id;
    private String subject;
    @NotBlank(message = "Recipeint is Required")
    private String recipient;
    private String body;
    private NotifcationType type;
    private final LocalDateTime createdAt = LocalDateTime.now();
    private boolean isHtml;
}
