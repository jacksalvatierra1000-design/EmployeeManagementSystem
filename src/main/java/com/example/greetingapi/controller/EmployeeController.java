package com.example.greetingapi.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.greetingapi.dto.EmployeeRequest;
import com.example.greetingapi.entity.Employee;
import com.example.greetingapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }
    	
    @PostMapping
    public Employee createEmployee(@Valid @RequestBody EmployeeRequest request) {

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setAge(request.getAge());
        employee.setSalary(request.getSalary());

        return employeeService.saveEmployee(employee);
    }
        @PutMapping("/{id}")
        public Employee updateEmployee(
                @PathVariable Long id,
                @Valid @RequestBody EmployeeRequest employeeDetails) {
            return employeeService.updateEmployee(id, employeeDetails);
        }  
        
        @DeleteMapping("/{id}")
        public void deleteEmployee(@PathVariable Long id) {
            employeeService.deleteEmployee(id);
        }
        
        
}       
        
        
        
        
        
        
        
