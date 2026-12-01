package com.lucassouza.viacep_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ViacepApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ViacepApiApplication.class, args);
	}
}