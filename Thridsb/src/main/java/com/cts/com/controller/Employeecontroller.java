package com.cts.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cts.com.model.Employee;
import com.cts.com.repository.Employeerepository;

@Controller

public class Employeecontroller {
	@Autowired
	Employeerepository employeerepository;
//	
//	@RequestMapping("/home")
//	public String home() {
//		return "index.jsp";
//	}
	@RequestMapping("/addEmp")
	public String createEmployee(Employee employee) {
		employeerepository.save(employee);
		return "index.jsp";
	}

}
