package com.aababou.FoodApp;

import com.aababou.FoodApp.email_notification.dtos.NotificationDto;
import com.aababou.FoodApp.email_notification.services.NotificationService;
import com.aababou.FoodApp.enums.NotifcationType;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@RequiredArgsConstructor
public class FoodAppApplication {

	private final NotificationService notificationService;

	public static void main(String[] args) {
		SpringApplication.run(FoodAppApplication.class, args);
	}

	@Bean
	CommandLineRunner init() {
		return args -> {
			NotificationDto notificationDto = NotificationDto.builder()
					.recipient("otmaneaababou@gmail.com")
					.subject("hello otmane")
					.body("hello otmane this a mail test")
					.type(NotifcationType.EMAIL)
					.build();

			notificationService.sendEmail(notificationDto);
		};
	}
}
