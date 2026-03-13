package com.example.employeecrud.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.employeecrud.model.Employee;

public interface EmployeeRepository extends MongoRepository<Employee,String> {

}