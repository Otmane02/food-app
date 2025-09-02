package com.aababou.FoodApp.email_notification.services;

import com.aababou.FoodApp.email_notification.dtos.NotificationDto;
import com.aababou.FoodApp.email_notification.entity.Notification;
import com.aababou.FoodApp.email_notification.repositories.NotificationRepository;
import com.aababou.FoodApp.enums.NotifcationType;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

/*
author otman
    */
@RequiredArgsConstructor
@Service
@Slf4j
public class NotificationServiceImpl implements NotificationService {
    private final JavaMailSender mailSender;
    private final NotificationRepository notificationRepository;


    @Override
    @Async
    public void sendEmail(NotificationDto notificationdto) {

        log.info("inside sendNotification");
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,
                    MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    StandardCharsets.UTF_8.name());

            helper.setTo(notificationdto.getRecipient());
            helper.setSubject(notificationdto.getSubject());
            helper.setText(notificationdto.getBody(),notificationdto.isHtml());

            mailSender.send(mimeMessage);

            //Save to Data Base
            Notification notificationToSave = Notification.builder()
                    .recipient(notificationdto.getRecipient())
                    .subject(notificationdto.getSubject())
                    .body(notificationdto.getBody())
                    .type(NotifcationType.EMAIL)
                    .isHtml(notificationdto.isHtml())
                    .build();

            notificationRepository.save(notificationToSave);
            log.info("notification saved to database");

        }catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

    }
}
