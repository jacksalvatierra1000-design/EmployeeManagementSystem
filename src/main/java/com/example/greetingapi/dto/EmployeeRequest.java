package com.example.greetingapi.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class EmployeeRequest {
	@NotBlank(message = "Employee name is required")
	private String name;

	@Min(value = 18, message = "Employee must be at least 18 years old")
	private int age;

	@NotNull(message = "Employee salary is required")
	private Double salary;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Double getSalary() {
	    return salary;
	}

	public void setSalary(Double salary) {
	    this.salary = salary;
	}
	
	
	
	
	

}
