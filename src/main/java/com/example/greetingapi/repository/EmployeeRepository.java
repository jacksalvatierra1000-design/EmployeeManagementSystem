package com.example.greetingapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.greetingapi.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}