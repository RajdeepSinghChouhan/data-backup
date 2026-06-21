package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.service.EmployeeAddressService;
import in.ashokit.service.PersonPassportService;
import in.ashokit.service.UserRolesService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctxt = SpringApplication.run(Application.class, args);
//		PersonPassportService person = ctxt.getBean(PersonPassportService.class);
		
//		person.savePersonWithPassword();
//		person.getPerson(1);
		
//		EmployeeAddressService employee = ctxt.getBean(EmployeeAddressService.class); 
		
//		employee.saveEmployeeWithAddress();
//		employee.getEmpById(1);
		
		UserRolesService user = ctxt.getBean(UserRolesService.class);
		
		user.saveUserWithRoles();
	}

}
