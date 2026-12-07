package com.miszunXD.gitmicro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class GitmicroApplication {

	public static void main(String[] args) {
		SpringApplication.run(GitmicroApplication.class, args);
	}

}
