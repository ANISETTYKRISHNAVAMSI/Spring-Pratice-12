package com.cts.com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
public class BookmyshowServiceApplication {
	@Autowired
	RestTemplate rt;
	@GetMapping("/book")
	public String bookmyshow(){
		String res1 = rt.getForObject("http://localhost:8085/notification/send", String.class);
		String res2 = rt.getForObject("http://localhost:8086/paytm/pay", String.class);
		return res1 +" "+res2;
	}
	

	public static void main(String[] args) {
		SpringApplication.run(BookmyshowServiceApplication.class, args);
	}
	
	@Bean
	public RestTemplate getRestTemplate() {
		return new RestTemplate();
	}
	

}
