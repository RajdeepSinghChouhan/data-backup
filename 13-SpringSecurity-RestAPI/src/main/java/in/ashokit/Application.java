package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.runner.MyRunner;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
//		MyRunner bean = context.getBean(MyRunner.class);
//		try {
//			bean.run(null);
//		} catch (Exception e) {	
//			e.printStackTrace();
//		}
	}

}
