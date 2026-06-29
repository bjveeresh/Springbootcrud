package com.example.springboot_crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.springboot_crud.dao.Employeedao;
import com.example.springboot_crud.dto.Employee;

@Service
public class Employeeservice {
	@Autowired
	Employeedao employeedao;
	public String insertdata(Employee employee)
	{
		return employeedao.insertdata(employee);
		
	}
	
	public Employee fetchById(int id)
	{
		return employeedao.fetchById(id);
	}
	public List<Employee> fetchAll()
	{
		return employeedao.fetchAll();
	}
	
	public String deleteById(int id)
	{
		
		return employeedao.deleteById(id);
		
	}
	
	public String deleteByAll()
	{
		
		return employeedao.deleteAll();
		
	}
	public String insertAllData( List<Employee> employee) {
		return employeedao.insertAllData(employee);
	}
	
	public String  update( Employee employee) {
		return employeedao.update(employee);
	}


}
