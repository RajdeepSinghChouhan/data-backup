package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.dto.User;
import in.ashokit.repository.UserRepo;

@Controller
public class UserController 
{
	@Autowired
	private UserRepo userRepo;
	@GetMapping("/")
	public String loadForm(Model model)
	{
		model.addAttribute("user",new User());
		return "index";
	}
	
	@PostMapping("/save-user")
	public String handleForm(User user,Model model)
	{
		userRepo.save(user);
		return "index";
	}
	
	@GetMapping("/showusers")
	public String fetchUser(Model model)
	{
		List<User> users = userRepo.findAll();
		model.addAttribute("users",users);
		return "displaytable";
	}
	
	@GetMapping("/edituser/{id}")
	public String editUser(@PathVariable Integer id,Model model)
	{
		User userobj = userRepo.findById(id).get();
		model.addAttribute("user",userobj);		
		return "edituser";
	}
	
	@PostMapping("/update-user")
	public String updateUser(User user,Model model)
	{
		userRepo.save(user);
		model.addAttribute("msg","User updated");
		return "index";
	}
	
	@GetMapping("/deleteuser/{id}")
	public String deleteUser(@PathVariable Integer id,Model model)
	{
		userRepo.deleteById(id);
		return "redirect:/showusers";
	}
}