package in.ashokit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController 
{
	public MsgRestController()
	{
		System.out.println("*** MsgRestController :: Constructor");
	}
	@GetMapping("/")
	public String welcome()
	{ 
		return "Welcome to SpringBoot";
	}
}
