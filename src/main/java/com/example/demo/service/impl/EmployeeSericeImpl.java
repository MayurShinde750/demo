package com.example.demo.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

@Service
public class EmployeeSericeImpl implements EmployeeService {

    private final CommandLineRunner testLombokRunner;

	private EmployeeRepository employeeRepository;
	
	public EmployeeSericeImpl(EmployeeRepository employeeRepository, CommandLineRunner testLombokRunner) {
		super();
		this.employeeRepository = employeeRepository;
		this.testLombokRunner = testLombokRunner;
	}


	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}


	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}


	@Override
	public Employee getEmployeeById(Long id) {
		/* Optional<Employee> employee = employeeRepository.findById(id);
		if(employee.isPresent()) {
			return employee.get();
		} else {
			throw new ResourceNotFoundException("Employee", "Id", id);
		} */
		
		// instead of using if else block , we can use lambda expression
		return employeeRepository.findById(id).orElseThrow(() -> 
		               new ResourceNotFoundException("Employee", "Id", id));
	}


	@Override
	public Employee updateEmployee(Employee employee, Long id) {
		// first we need to check weather emp with given id is present in DB or not.
		Employee existingEmployee = employeeRepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("Employee", "Id", id));
		
		existingEmployee.setFirstName(employee.getFirstName());
		existingEmployee.setLastName(employee.getLastName());
		existingEmployee.setEmail(employee.getEmail());
		
		// save existing employee to DB
		employeeRepository.save(existingEmployee);
		return existingEmployee;
		
	}

	@Override
	public void deleteEmployee(Long id) {
		// before delete the emp , first we need to check, if that emp is available or not in DB
		employeeRepository.findById(id).orElseThrow(() -> 
		                              new ResourceNotFoundException("Employee", "Id", id) );
		employeeRepository.deleteById(id);
		
	} 


	

}
