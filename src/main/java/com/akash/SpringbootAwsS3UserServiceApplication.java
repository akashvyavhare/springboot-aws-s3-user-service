package com.akash;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SpringbootAwsS3UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootAwsS3UserServiceApplication.class, args);
	}

}
