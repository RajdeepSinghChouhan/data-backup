package in.ashokit;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class WelcomeRestController {

	@Value("${msg}")
	private String msg;
	
	@Autowired
	private Environment env;
	
	@GetMapping("/welcome")
	public String getWelcomeMsg()
	{
		//to run the api on random ports 
		String port = env.getProperty("server.port");
		
		
		return msg + " ( "+port+" )";
	}
	@GetMapping("/welcome-txt")
	public String getWelcomeMsgTxt()
	{
		//to run the api on random ports 
		String port = env.getProperty("server.port");
		
		
		return "Welcome TXT " + " ( "+port+" )";
	}
	
}
