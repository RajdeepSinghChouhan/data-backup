package in.ssf.userservice.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ssf.userservice.dto.UserInfoDto;
import in.ssf.userservice.model.UserService;
import in.ssf.userservice.service.UserServiceService;

@RestController
@RequestMapping("/user")
public class UserRestController {
	
	@Autowired
	private UserServiceService userService;
	
	@PostMapping("/data")
	public String saveData(@RequestBody UserInfoDto request)
	{
		return userService.saveUserDetails(request);
	}
	
	@GetMapping("/data")
	public UserService getData(@RequestHeader("X-User-Name") String username)
	{
		return userService.getUserData(username);
	}
	
	
	@GetMapping("/me/{userId}")
	public UserService getDataByUserId(@PathVariable Long userId)
	{
		return userService.getUserDataByUserId(userId);
	}
	
	@PutMapping("/data")
	public String updateData(@RequestBody UserInfoDto request,
							@RequestHeader("X-User-Name") String username )
	{
		return userService.updateUserDetails(request,username);
	}
	
	
}
