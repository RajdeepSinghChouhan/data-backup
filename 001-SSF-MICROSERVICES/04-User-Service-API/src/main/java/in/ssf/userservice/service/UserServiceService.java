package in.ssf.userservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ssf.userservice.dto.UserInfoDto;
import in.ssf.userservice.model.UserService;
import in.ssf.userservice.repo.UserServiceRepo;

@Service
public class UserServiceService {
	
	@Autowired
	private UserServiceRepo userRepo;
	
	public String saveUserDetails(UserInfoDto dto)
	{
		UserService userService = new UserService();
		userService.setUsername(dto.getUsername());
		userService.setFullName(dto.getFullName());
		userService.setEmail(dto.getEmail());
		userService.setAddress(dto.getAddress());
		userService.setPhone(dto.getPhone());
		userService.setProfileImage(dto.getProfileImage());
		userRepo.save(userService);
		System.out.println("User Details Saved");
		return "Detials Saved";
	}
	
	public UserService getUserData(String username)
	{
		System.out.println("username = "+username);
		UserService userService = userRepo.findByUsername(username)
									.orElseThrow(()->
									new RuntimeException("User not Found")
											);
		return userService;
	}
	
	public UserService getUserDataByUserId(Long userId)
	{
		
		UserService userService = userRepo.findById(userId) 
									.orElseThrow(()->
									new RuntimeException("User not Found")
											);
		return userService;
	}
	
	public String updateUserDetails(UserInfoDto dto,String username)
	{
		System.out.println("username = "+username);
		UserService userService = userRepo.findByUsername(username)
									.orElseThrow(()->
									new RuntimeException("User not Found")
											);
											
		if(dto.getFullName() != null)
			userService.setFullName(dto.getFullName());

		if(dto.getEmail() != null)
			userService.setEmail(dto.getEmail());

		if(dto.getPhone() != null)
			userService.setPhone(dto.getPhone());

		if(dto.getProfileImage() != null)
			userService.setProfileImage(dto.getProfileImage());
		
		if(dto.getAddress()!=null)
			userService.setAddress(dto.getAddress());
		
		userRepo.save(userService);
		System.out.println("User Details Updated");
		return "Detials Updated";
	}
	
	
}
