package com.cts.com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.com.model.Customer;
import com.cts.com.service.CustomerService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/customer")
@Slf4j
public class CustomerController {
	 @Autowired
	 CustomerService customerService;
	 
	 @PostMapping("/add")
	 public Customer addCustomer(@RequestBody Customer customer) {
		 return customerService.addCustomer(customer);
	 }
	 
	 @GetMapping("/fetch")
	 public List<Customer> getAllCustomer(){
		 return customerService.getAllCustomer();
	 }
	 
	 @GetMapping("/fetch/{custId}")
	 public Customer getcustomerById(@PathVariable int custId) {
		 return customerService.getcustomerById(custId);
	 }
	 
	 @PutMapping("/update")
	 public Customer updateCustomer(@RequestBody Customer customer) {
		 return customerService.updateCustomer(customer);
	 }
      
	 @DeleteMapping("/delete/{custId}")
	 public String  deteleCustomer(@PathVariable int custId) {
		 return customerService.deteleCustomer(custId);
	 }
}
