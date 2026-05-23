package com.demoproject.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoApplicationController {

	/*Using Constructor Injection*/
	private final DemoApplicationService demoApplicationService;
	
	public DemoApplicationController(DemoApplicationService demoApplicationService) {
		this.demoApplicationService = demoApplicationService;
	}
	
	/*Fetch all Employees from the MSSQL SERVER*/
	@GetMapping("/employees")
	public List<Employee> getAllEmployees()
	{
		return demoApplicationService.getAllEmployees();
	}

	/*Fetch Employee by ID*/
	@GetMapping("/employees/{id}")
	public Optional<Employee> getEmployeeById(@PathVariable int id)
	{
		return demoApplicationService.findEmployeeById(id);
	}
	/*Create Employee*/
	@PostMapping("/employees")
	public void createEmployee(@RequestBody Employee employee)
	{
		demoApplicationService.createEmployee(employee);
	}
	/*Update Employee by ID*/
	@PutMapping("/employees/{id}")
	public void updateEmployee(@RequestBody Employee employee,@PathVariable int id)
	{
		demoApplicationService.updateEmployee(employee);
	}
	/*Delete Employee by ID*/
	@DeleteMapping("/employees/{id}")
	public void deleteEmployee(@PathVariable int id)
	{
	 demoApplicationService.deleteEmployee(id);
	}
	
}
