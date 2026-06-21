package in.ashokit.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

//@Component
public class MyRunner implements ApplicationRunner{

	@Autowired
	public JdbcTemplate jdbcTemplate;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String usersQuery = "insert into user1(username,password,enabled) values(?,?,?)";
		String authQuery = "insert into authorities(username,authority) values(?,?)";
		
		jdbcTemplate.update(usersQuery,"John",encoder.encode("john@123"),1);
		jdbcTemplate.update(usersQuery,"Allen",encoder.encode("allen@123"),0);
		jdbcTemplate.update(usersQuery,"Mark",encoder.encode("mark@123"),1);
		System.out.println("users inserted");
		jdbcTemplate.update(authQuery,"John","ROLE_ADMIN");
		jdbcTemplate.update(authQuery,"Allen","ROLE_ADMIN");
		jdbcTemplate.update(authQuery,"Mark","ROLE_USER");
		System.out.println("authorities inserted");
		
	}
}
