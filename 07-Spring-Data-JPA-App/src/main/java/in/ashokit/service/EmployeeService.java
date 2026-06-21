package in.ashokit.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entities.Employee;
import in.ashokit.repo.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepo;
	private List<Employee> byDateCreatedBetween;
	
	public void saveEmp() {
		Employee e = new Employee();
		e.setName("Mohit");
		e.setSalary(500.0);
		
		empRepo.save(e);
		System.out.println("Employee Saved = "+e);
	}
	
	public void updateEmp()
	{
		Employee e = new Employee();
		e.setId(1);
		e.setName("Rajdeep");
		e.setSalary(100.0);
		Employee updatedEmp = empRepo.save(e);
		System.out.println(updatedEmp);
	}
	
	public void getEmpByTime()
	{
		LocalDate today = LocalDate.now();
		LocalDateTime atStartOfDay = today.atStartOfDay();
		LocalDateTime endOfDay = today.atTime(LocalTime.MAX);
		List<Employee> byDateCreated= empRepo.findByDateCreatedBetween(atStartOfDay, endOfDay);
		byDateCreated.forEach(System.out::println);
	}
}
