package com.cts.com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class controller {
	@GetMapping("/send")
	public String sendEmail() {
		return "sends emails of the controller";
	}

}
