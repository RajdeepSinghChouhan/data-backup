package in.ashokit.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.model.User;

@RestController
@RequestMapping(value = "/api")

//Just making a simple example thats why using hashmap instead of db
public class UserRestController {
	Map<String,User> users;
	
	public UserRestController()
	{
		users = new HashMap<>();
		users.put("mike@gmail.com",new User("mike","artheon","mike@gmail.com",123456789));
		users.put("jane@gmail.com",new User("jane","markam","jane@gmail.com",123456789));
		users.put("john@gmail.com",new User("john","doe","john@gmail.com",123456789)); 
	}
	
	@GetMapping(value="/user/{email}")
	public ResponseEntity<User> getUser(@PathVariable("email")String email)
	{
		return ResponseEntity.ok(users.get(email));
	}
	
	@GetMapping(value="/users")
	public ResponseEntity<Map<String,User>> getUsers()
	{
	    return ResponseEntity.ok(users);
	}
}
