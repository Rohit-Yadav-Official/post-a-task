package com.jobapp.post_a_task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class PostATaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(PostATaskApplication.class, args);
	}

}
