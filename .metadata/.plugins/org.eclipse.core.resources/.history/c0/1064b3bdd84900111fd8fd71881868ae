package in.ashokit.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class MyApplicationSecurity 
{
	@Autowired
	DataSource dataSource;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.authorizeHttpRequests(auth -> auth
				.requestMatchers(HttpMethod.DELETE, "/user/*").hasRole("ADMIN")
	            .requestMatchers(HttpMethod.POST, "/user").authenticated()
	            .requestMatchers(HttpMethod.PUT, "/user/*").hasRole("ADMIN")
	            .requestMatchers(HttpMethod.GET, "/**").permitAll())
	            .httpBasic(Customizer.withDefaults());
		
			http.csrf(CsrfConfigurer::disable);
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
//@Bean
//	public UserDetailsService userDetailsService()
//	{
//		UserDetails adminUserDetails = User.builder().username("John")
//													 .password(passwordEncoder().encode("john@123"))
//													 .roles("ADMIN").build();
//		UserDetails userDetails = User.builder().username("Allen")
//				 								.password(passwordEncoder().encode("allen@123"))
//				 								.roles("USER").build();
//		return new InMemoryUserDetailsManager(adminUserDetails,userDetails);
//	}
	
	@Bean
	public UserDetailsService userDetailsService()
	{
		return new JdbcUserDetailsManager(dataSource);
	}
	
}
 