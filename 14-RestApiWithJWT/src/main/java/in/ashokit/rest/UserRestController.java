package in.ashokit.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.dto.Credentials;
import in.ashokit.dto.JwtResponse;
import in.ashokit.dto.User;
import in.ashokit.repository.UserRepo;
import in.ashokit.util.JwtUtil;

@RestController
public class UserRestController {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired 
	private AuthenticationManager authenticationManager; 
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	//I can also user this 
	//@GetMapping("/users")
	

	//but this is more good it means url is users and it produces application or json format
	//if i not use this .then also it created and send in json format ..but it is just for clearance
	
	
	//it gives all users
	@GetMapping(value="/users" , produces= {"application/json"})
	public ResponseEntity<List<User>> getUsers(){
		List<User> userList = userRepo.findAll();
		return ResponseEntity.status(200)
				.body(userList);
		
	}
	
	
	
	//taking data from url  
	//it gives user by id using pathvariable
	@GetMapping(value="/user/path/{userId}", produces= {"application/json"})//to get this http://localhost:8080/user/path/1 if more than one then separate by /
	public ResponseEntity<User> getUserById(@PathVariable Integer userId)
	{
//		User user = userRepo.findById(userId).orElseThrow();
//		return ResponseEntity.status(200)
//							.body(user);
		
		//the upper code works fine if user send valid request means avaialble id 
		//if id is not then we got unexpected error
		//so we handle it by if else
		
		Optional<User> user = userRepo.findById(userId);
		if(user.isPresent())
		{
			return ResponseEntity.status(200)
					.body(user.get());
		}
		else
		{
			return ResponseEntity.status(404)
					.body(null);
		}
	}
	
	//it gives user by id using RequestParam
	@GetMapping(value="/user/request" , produces= {"application/json"}) //to get this http://localhost:8080/user/request?userId=1 if more than one then separate by & 
	public ResponseEntity<User> getUserByid(@RequestParam Integer userId)
	{
		Optional<User> user = userRepo.findById(userId);
		if(user.isPresent())
		{
			return ResponseEntity.status(200)
					.body(user.get());
		}
		else
		{
			return ResponseEntity.status(404)
					.body(null);
		}	
	}
	
	//save the data 
	@PostMapping(value="/user", produces= {"application/json"} , consumes={"application/json"})
	public ResponseEntity<User> addUser(@RequestBody User user)
	{
		User savedUser = userRepo.save(user);
		return ResponseEntity.status(201)
							.body(savedUser);
	}
	
	//update the data 
	@PutMapping(value="/user/{userId}" , produces={"application/json"}, consumes={"application/json"})
	public ResponseEntity<User> updateUser(@PathVariable Integer userId , @RequestBody User user )
	{
		User u = userRepo.findById(userId).orElseThrow();
		u.setEmail(user.getEmail());
		u.setName(user.getName());
		u.setPhno(user.getPhno());
		User updatedUser = userRepo.save(u);
		return ResponseEntity.status(200)
							.body(updatedUser);
	}

	@DeleteMapping(value="/user/{userId}" , produces={"application/json"})
	public ResponseEntity<Void> deleteUser(@PathVariable Integer userId)
	{
		  if (!userRepo.existsById(userId)) {
		        return ResponseEntity.notFound().build(); // 404
		    }
		userRepo.deleteById(userId);
		 return ResponseEntity.noContent().build();
	} 
	
	@PostMapping(value="/login", produces= {"application/json"} , consumes={"application/json"})
	public ResponseEntity<JwtResponse> clientLogin(@RequestBody Credentials credentials)
	{
		Authentication authentication = new UsernamePasswordAuthenticationToken(credentials.getName(), credentials.getPassword());
		
		authenticationManager.authenticate(authentication);
		
		String token = jwtUtil.generateToken(credentials.getName());
		JwtResponse jwtResponse = new JwtResponse();
		jwtResponse.setName(credentials.getName());
		jwtResponse.setToken(token);
		return ResponseEntity.ok(jwtResponse);
		
	}
}

