package in.ashokit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController; 

@RestController
@RefreshScope
class GreetRestController {

	@Value("${msg}")
	private String greetMsg;
	
	@Autowired
	public WelcomeAPIClient welcomeAPIClient;
	
	@GetMapping("/greet")
	public String greetMessage()
	{
		//By RestTemplate
//		String url = "http://localhost:8081/welcome";
//		
//		RestTemplate rt = new RestTemplate();
//		
//		ResponseEntity<String> forEntity = rt.getForEntity(url, String.class);
//		String welcomeApiMsg = forEntity.getBody();
//		
//		By Feign Client 
//		
		String welcomeApiMsg = welcomeAPIClient.invokeWelcomeApi(); 
		
		return greetMsg +" , " + welcomeApiMsg;
	}
	@GetMapping("/greet-txt")
	public String greetMessageTxt()
	{
		String welcomeApiMsg = welcomeAPIClient.invokeWelcomeApi(); 
		
		return "Greet Msg Text " +" , " + welcomeApiMsg;
	}
}
