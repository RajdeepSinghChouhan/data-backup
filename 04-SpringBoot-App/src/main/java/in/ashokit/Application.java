package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import in.ashokit.service.UserService;

@SpringBootApplication
@ComponentScan(basePackages = {"in.ashokit","com.tsc"})
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctxt = SpringApplication.run(Application.class, args);
//		UserService userService = ctxt.getBean(UserService.class);
//		userService.printName(100);
	}
}
