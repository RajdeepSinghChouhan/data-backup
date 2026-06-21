package in.ashokit.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Address;
import in.ashokit.entity.Employee;
import in.ashokit.repository.EmployeeRepository;

@Service
public class EmployeeAddressService {
	
	@Autowired
	private EmployeeRepository empRepo;
	public void saveEmployeeWithAddress()
	{
		Address a1 = new Address();
		a1.setCity("DWS");
		a1.setState("MP");
		a1.setType("Present");
		
		Address a2 = new Address();
		a2.setCity("IND");
		a2.setState("MP");
		a2.setType("Permanent");
		
		Employee e = new Employee();
		e.setEmpName("Rajdeep");
		e.setEmpSalary(100000.0);
//		Association Mapping
		a1.setEmp(e);
		a2.setEmp(e);
		
		e.setAddress(Arrays.asList(a1,a2));
		
		empRepo.save(e);
	}
	public void getEmpById(Integer id)
	{
		empRepo.findById(id);
	}
}
