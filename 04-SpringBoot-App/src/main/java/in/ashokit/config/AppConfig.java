package in.ashokit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.ashokit.service.SecurityService;

@Configuration
public class AppConfig {

	public AppConfig() {
		System.out.println("*** AppConfig :: Constructor");
	}
	@Bean
	public SecurityService createInstance()
	{
		SecurityService ss = new SecurityService("/register","/login","/contact-us","about-us");
		return ss;
	}
}
