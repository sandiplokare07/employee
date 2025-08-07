package in.sal.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sal.employee.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long>
{
	
}
