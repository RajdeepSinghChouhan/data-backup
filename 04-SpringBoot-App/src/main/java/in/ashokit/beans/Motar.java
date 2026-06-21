package in.ashokit.beans;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Motar {

	@PostConstruct
	public void doWork()
	{
		System.out.println("Motor is working...");
	}
	public void init()
	{
		System.out.println("Motar Started... (init)");
	}
	@PreDestroy
	public void destroy()
	{
		System.out.println("Motor Stopped... (destroy)");
	}

}
