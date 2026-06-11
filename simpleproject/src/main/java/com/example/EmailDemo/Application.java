package com.example.EmailDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		 ApplicationContext  context = SpringApplication.run(Application.class, args);
	   UserEmail message = context.getBean(UserEmail.class);
	   UserEmail.registerUserEmail("sam@1234");
	}

}
