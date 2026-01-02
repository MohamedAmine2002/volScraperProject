package com.example.BackendVolScraper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class BackendVolScraperApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendVolScraperApplication.class, args);
	}

}
