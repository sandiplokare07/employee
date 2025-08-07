package in.sal.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sal.employee.entity.EmployeeEntity;
import in.sal.employee.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController 
{
	@Autowired
	private EmployeeService service;
	
	@GetMapping
	public List<EmployeeEntity> getall()
	{
		return service.getAllEmployee();
	}
	@GetMapping("/{id}")
	public EmployeeEntity getById(@PathVariable Long id)
	{
		return service.getById(id);
	}
	@PostMapping
	public EmployeeEntity create(@RequestBody EmployeeEntity e)
	{
		return service.save(e);
	}
	@PutMapping("/{id}")
	public EmployeeEntity update(@PathVariable long id,@RequestBody EmployeeEntity e)
	{
		e.setId(id);
		return service.save(e);
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable long id)
	{
		service.deleteId(id);
		
	}
	
}
