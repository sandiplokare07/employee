package in.sal.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sal.employee.entity.EmployeeEntity;
import in.sal.employee.repository.EmployeeRepository;

@Service
public class EmployeeService 
{
	@Autowired
	private EmployeeRepository repo;
	
	public List<EmployeeEntity> getAllEmployee()
	{
		
		return repo.findAll();
	}
	public EmployeeEntity getById(Long id)
	{
		Optional<EmployeeEntity> emp = repo.findById(id);
		if(emp.isEmpty()) {
			throw new RuntimeException("Student ID not found "+id);
		}
		return emp.get();
		//return repo.findById(id).orElse(null);
	}
	public void deleteId(Long id)
	{
		
		 repo.deleteById(id);
		
	}
	public EmployeeEntity save(EmployeeEntity e)
	{
		
		return repo.save(e);
	}
}
