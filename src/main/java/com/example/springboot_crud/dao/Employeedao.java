package com.example.springboot_crud.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.springboot_crud.dto.Employee;
import com.example.springboot_crud.repository.Employeerepository;

@Repository
public class Employeedao {
	@Autowired
	Employeerepository employeerepository;
	
	public String insertdata(Employee employee)
	{
		employeerepository.save(employee);
		return "data inserted";
		
	}
	public  Employee fetchById(int id) {
		Optional<Employee> oe=employeerepository.findById(id);
		Employee employee=oe.get();
		return employee;
	}
	public List<Employee> fetchAll()
	{
		return employeerepository.findAll();
	}
	
	public String deleteById(int id)
	{
		employeerepository.deleteById(id);
		return "data deleted";
		
	}
	
	public String deleteAll()
	{
		employeerepository.deleteAll();
		return "data deleted";
		
	}
	
	public String insertAllData(List<Employee> employee) {
		employeerepository.saveAll(employee);
		return "all data inserted";
	}
	
	public String  update( Employee employee) {
		employeerepository.save(employee);
		return "data updated";
	}

}
