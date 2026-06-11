package com.cts.com.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cts.com.model.Employee;
@Repository
public interface Employeerepository extends CrudRepository <Employee,Integer> {
       
}
