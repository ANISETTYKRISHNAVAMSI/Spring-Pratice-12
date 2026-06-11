package com.example.demo.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
 class Controllertest {
	@RequestMapping("/msg")
	public String S () {
		return "first page on the   local host never stop learning of it ";
	}

}
