package in.ashokit.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Roles;
import in.ashokit.entity.User;
import in.ashokit.repository.UserRepository;

@Service
public class UserRolesService {

	@Autowired
	private UserRepository userRepo; 
	public void saveUserWithRoles()
	{
		User u1 = new User();
		u1.setName("Mohit");
		u1.setPhoneNum(9977758899l);
		
		User u2 = new User();
		u2.setName("Rohit");
		u2.setPhoneNum(7489989261l);
		
		User u3 = new User();
		u3.setName("Gautam");
		u3.setPhoneNum(8883928321l);
		
		Roles r1 = new Roles();
		r1.setName("Dancer");
		r1.setStatus("a");
		
		Roles r2 = new Roles();
		r2.setName("Actor");
		r2.setStatus("1");
		
		Roles r3 = new Roles();
		r3.setName("Singer");
		r3.setStatus("b");
		
//		Association mapping
		u1.setRole(Arrays.asList(r1,r2));
		u2.setRole(Arrays.asList(r2,r3));
		u3.setRole(Arrays.asList(r1,r3));
		
		r1.setUser(Arrays.asList(u1,u2));
		r2.setUser(Arrays.asList(u2,u3));
		r3.setUser(Arrays.asList(u3,u1));
		
		userRepo.saveAll(Arrays.asList(u1,u2,u3));
	}
}
