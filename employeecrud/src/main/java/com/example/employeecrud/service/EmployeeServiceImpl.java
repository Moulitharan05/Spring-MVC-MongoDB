package com.example.employeecrud.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.employeecrud.model.Employee;
import com.example.employeecrud.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Employee updateEmployee(String id, Employee employee) {
        Employee emp = repository.findById(id).orElse(null);

        if(emp != null){
            emp.setName(employee.getName());
            emp.setEmail(employee.getEmail());
            emp.setLocation(employee.getLocation());
            return repository.save(emp);
        }

        return null;
    }

    public void deleteEmployee(String id) {
        repository.deleteById(id);
    }
}
