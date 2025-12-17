package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Employee;

public interface EmployeeService {
	// write a save employee method and argument type is employee
	Employee saveEmployee(Employee employee);
	
	// here we need to add the getallemployees method which is having return as List of type employee
	List<Employee> getAllEmployees();
	
	// here we need to add the getemployeebyid method which is having return type of type employee
	Employee getEmployeeById(Long id);
	
	// here we need to add the updateEmployee method 
	Employee updateEmployee(Employee employee, Long id);
	
	// here we need to add the deleteEmployee method
	void deleteEmployee(Long id);

}
