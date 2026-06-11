package com.cts.com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;import com.cts.com.exception.ResourceNotFoundException;
import com.cts.com.model.Customer;
import com.cts.com.repository.CustomerRepository;

@Service
public class CustomerService {
	@Autowired
	CustomerRepository customerRepository;
	public Customer addCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	
	public List<Customer> getAllCustomer(){
		 return customerRepository.findAll();
	 }

	
	public Customer getcustomerById(int custId) {
		return customerRepository.findById(custId).orElseThrow(()->new ResourceNotFoundException("id not found));"));
	}
	
	public Customer updateCustomer(Customer customer) {
		Customer cust = customerRepository.findById(customer.getCustid()).orElseThrow(()->new ResourceNotFoundException ("id not found));"));
		customer.setCustName(cust.getCustName());
		customer.setCustAdd(cust.getCustAdd());
		return customerRepository.save(cust);
	}

	public String deteleCustomer(int custId) {
		Customer cust = customerRepository.findById(custId).orElseThrow(()->new ResourceNotFoundException ("id not found));"));
		customerRepository.delete(cust);
		return "Delete sucessfully by using the id ";
	}
}
