package com.cts.com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringController {
	@GetMapping("/msi")
	public String addsmg() {
		return "i have done securty of spring bott";
	}

}
