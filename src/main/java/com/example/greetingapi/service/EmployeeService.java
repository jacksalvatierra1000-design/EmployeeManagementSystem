package com.example.greetingapi.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.greetingapi.dto.EmployeeRequest;
import com.example.greetingapi.entity.Employee;
import com.example.greetingapi.repository.EmployeeRepository;

@Service
public class EmployeeService {
	public Employee saveEmployee(Employee employee) {
	    return employeeRepository.save(employee);
	}
	
	public List<Employee> getAllEmployees() {
	    return employeeRepository.findAll();
	}
	public Employee getEmployeeById(Long id) {
	    return employeeRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));
	}
	public Employee updateEmployee(Long id, EmployeeRequest employeeDetails) {
	    Employee existingEmployee = getEmployeeById(id);

	    existingEmployee.setName(employeeDetails.getName());
	    existingEmployee.setAge(employeeDetails.getAge());
	    existingEmployee.setSalary(employeeDetails.getSalary());

	    return employeeRepository.save(existingEmployee);
	}
	
	
	
	
	
	private final EmployeeRepository employeeRepository;
	public void deleteEmployee(Long id) {
	    employeeRepository.deleteById(id);
	}
	

	public EmployeeService(EmployeeRepository employeeRepository) {
	    this.employeeRepository = employeeRepository;
	}
	
	
	
	

}
