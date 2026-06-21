package in.ashokit.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import in.ashokit.filter.JwtFilter;

@EnableWebSecurity
@Configuration
public class MyApplicationSecurity 
{
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JwtFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.authorizeHttpRequests(auth -> auth
				.requestMatchers(HttpMethod.DELETE, "/user/*").hasRole("ADMIN")
	            .requestMatchers(HttpMethod.POST, "/user").authenticated()
	            .requestMatchers(HttpMethod.PUT, "/user/*").hasRole("ADMIN")
	            .requestMatchers(HttpMethod.GET, "/**").permitAll()
				.requestMatchers(HttpMethod.POST, "/login").permitAll())
	            .httpBasic(Customizer.withDefaults());
		
			http.csrf(CsrfConfigurer::disable);
			http.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
			http.sessionManagement(configurer->configurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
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
		 JdbcUserDetailsManager manager =
		            new JdbcUserDetailsManager(dataSource);

		    manager.setUsersByUsernameQuery(
		        "select username,password,enabled from user1 where username=?"
		    );

		    manager.setAuthoritiesByUsernameQuery(
		    	    "select username,authority from authorities where username=?"
		    	);

		    return manager;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http)
	{
		AuthenticationManagerBuilder builder = http.getSharedObject(AuthenticationManagerBuilder.class);
		builder.userDetailsService(userDetailsService()).passwordEncoder(passwordEncoder());
		return builder.build();
		
	}
	
}
 