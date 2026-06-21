package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.service.QuoteService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args); 
		QuoteService bean = run.getBean(QuoteService.class);
//		bean.getRandomQuote1();
//		bean.getRandomQuote2();
//		bean.getRandomQuote3();
		bean.getRandomQuoteAsync();
	}
}
