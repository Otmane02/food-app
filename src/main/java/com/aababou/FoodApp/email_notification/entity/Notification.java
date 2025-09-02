package com.aababou.FoodApp.email_notification.entity;

import com.aababou.FoodApp.enums.NotifcationType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
author otman
    */
@Entity
@Data
@Table(name = "notifications")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String subject;

    @NotBlank(message = "Recipeint is Required")
    private String recipient;

    @Lob
    private String body;

    @Enumerated(EnumType.STRING)
    private NotifcationType type;

    private final LocalDateTime createdAt = LocalDateTime.now();

    private boolean isHtml;
}
