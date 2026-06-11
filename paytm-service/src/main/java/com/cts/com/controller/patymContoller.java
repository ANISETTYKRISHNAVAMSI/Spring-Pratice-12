package com.cts.com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/paytm")
public class patymContoller {
	@GetMapping("/pay")
	public String paytmapps() {
		return "payment succesufully";
		
	}

}
