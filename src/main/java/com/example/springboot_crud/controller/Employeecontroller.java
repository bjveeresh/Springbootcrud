package com.example.springboot_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_crud.dto.Employee;

import com.example.springboot_crud.service.Employeeservice;

@RestController
@RequestMapping("/employees")
public class Employeecontroller {
	@Autowired
	
	Employeeservice employeeservice;
	@PostMapping
	public String insertdata(@RequestBody Employee employee)
	{
//		System.out.println(employee);
//		er.save(employee);
		
		 
		
		return employeeservice.insertdata(employee);
	}
	@GetMapping("/{id}")
	public Employee fetchById(@RequestBody Employee employee)
	{
		int id=employee.getId();
		return employeeservice.fetchById(id);
		
	} 
	@GetMapping("/hello")
	public List<Employee> fetchAll()
	{
		return employeeservice.fetchAll();
	}
	
	@DeleteMapping("/{id}")
	public String deleteById(@RequestBody Employee employee)
	{
		int id=employee.getId();
		return employeeservice.deleteById(id);		
	}
	@DeleteMapping
	public String deleteAll()
	{
		return employeeservice.deleteByAll();
	}
	@PostMapping("/all")
	public String insertAllData(@RequestBody List<Employee> employee) {
		return employeeservice.insertAllData(employee);
	}
	@PatchMapping
	public String  update(@RequestBody Employee employee) {
		return employeeservice.update(employee);
	}
	

}
