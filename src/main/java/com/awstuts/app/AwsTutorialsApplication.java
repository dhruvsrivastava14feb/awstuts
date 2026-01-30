package com.awstuts.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.awstuts.app.employee"})
public class AwsTutorialsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AwsTutorialsApplication.class, args);
	}

}
