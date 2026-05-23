package com.demoproject.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;


@Service
public class DemoApplicationService {
	
	
	/*Using Constructor Injection*/
	private final EmployeeRepository employeeRepository;
	
	public DemoApplicationService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;		
	}


	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	}


	public Optional<Employee> findEmployeeById(int id) {
		return Optional.ofNullable(employeeRepository.findById(id).orElse(new Employee()));
	}
	
	public void createEmployee(Employee employee) {
		employeeRepository.save(employee);
		
	}

	public void updateEmployee(Employee employee) {
		//Update Employee via save(). But employee payload must contain the primary key ID of the Employee table
		employeeRepository.save(employee);
	}

	public void deleteEmployee(int id) {
		employeeRepository.deleteById(id);
	}


	

}
