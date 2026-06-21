package in.ashokit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class AppSecutiyConfig {

	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http
	            .authorizeHttpRequests(auth ->
	                auth.anyRequest().permitAll()
	            )
	            .csrf(csrf -> csrf.disable());

	        return http.build();
	    }
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/api/**").authenticated()
//                .anyRequest().permitAll()
//            )
//            .oauth2ResourceServer(oauth2 ->
//                oauth2.jwt(Customizer.withDefaults())
//            )
//            .sessionManagement(session ->
//                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//            )
//            .csrf(csrf -> csrf.disable());
//
//        return http.build();
//    }
}