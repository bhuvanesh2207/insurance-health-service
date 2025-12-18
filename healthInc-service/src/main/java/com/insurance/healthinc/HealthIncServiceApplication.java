package com.insurance.healthinc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients

public class HealthIncServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HealthIncServiceApplication.class, args);
	}

}
