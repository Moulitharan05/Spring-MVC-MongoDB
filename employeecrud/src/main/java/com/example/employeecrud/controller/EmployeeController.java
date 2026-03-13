package com.example.employeecrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.employeecrud.model.Employee;
import com.example.employeecrud.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return service.saveEmployee(employee);
    }

    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees(){
        return service.getAllEmployees();
    }

    @GetMapping("/display/{employeeId}")
    public Employee getEmployee(@PathVariable String employeeId){
        return service.getEmployeeById(employeeId);
    }

    @PutMapping("/update/{employeeId}")
    public Employee updateEmployee(@PathVariable String employeeId,
                                   @RequestBody Employee employee){
        return service.updateEmployee(employeeId, employee);
    }

    @DeleteMapping("/delete/{employeeId}")
    public String deleteEmployee(@PathVariable String employeeId){
        service.deleteEmployee(employeeId);
        return "Employee Deleted Successfully";
    }
}