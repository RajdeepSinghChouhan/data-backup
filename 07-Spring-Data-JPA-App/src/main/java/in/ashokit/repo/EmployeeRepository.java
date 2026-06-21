package in.ashokit.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
		
	public List<Employee> findByDateCreatedBetween(LocalDateTime start,LocalDateTime end);

}
