package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.service.EmployeeService;
import in.ashokit.service.UserService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext ctxt = SpringApplication.run(Application.class, args);
		UserService userService = ctxt.getBean(UserService.class);
//		userService.saveUser();
		
//		userService.getUser(101);
//		userService.saveUsers();
//		userService.getAllUsers();
//		userService.getUserByCountry("India");
//		userService.invokeCustomQueries();
//		userService.deleteUserWithCustomQUery(104);
//		userService.getUsersPagination();
//		userService.getUsersWithQBE();
		
		EmployeeService empService = ctxt.getBean(EmployeeService.class);
//		empService.saveEmp();
		empService.updateEmp();
	}
}
 