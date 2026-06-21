package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.service.ExcelService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctxt = SpringApplication.run(Application.class, args);
		ExcelService excelService = ctxt.getBean(ExcelService.class);
		excelService.readingService("C:\\Users\\ASUS PC\\Documents\\Book1.xlsx");
		excelService.insertionService("C:\\Users\\ASUS PC\\Documents\\Book1.xlsx");
	}
}
