package com.example.greetingapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
    public Employee() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	public Employee(String name, int age, Double salary)
	{
		super();
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
		public Double getSalary() {
		    return salary;
		}

		public void setSalary(Double salary) {
		    this.salary = salary;
		}
		
	
	private String name;
    private int age;
    private Double salary;
}