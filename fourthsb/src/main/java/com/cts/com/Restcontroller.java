package com.cts.com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Restcontroller {
	@GetMapping("/apps")
  public String app() {
	  return " i know 30 percentage of sb";
  }
}
