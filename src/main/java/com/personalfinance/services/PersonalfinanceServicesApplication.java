package com.personalfinance.services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PersonalfinanceServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(PersonalfinanceServicesApplication.class, args);
	}

}
