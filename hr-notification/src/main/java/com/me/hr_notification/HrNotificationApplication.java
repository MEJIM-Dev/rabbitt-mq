package com.me.hr_notification;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class HrNotificationApplication {

	public static void main(String[] args) {
		SpringApplication.run(HrNotificationApplication.class, args);
	}

}
