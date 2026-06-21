package in.ashokit.service;

import org.springframework.stereotype.Service;

@Service
public class SecurityService {

	public SecurityService(String... urlToIgnore) {
		System.out.println("*** SecurityService  :: Construtor");
	}
}
