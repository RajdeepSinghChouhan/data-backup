package in.ashokit.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import in.ashokit.entities.UserInfo;
import in.ashokit.repo.UserInfoRepository;

@Service
public class UserService {
	
	@Autowired
	private UserInfoRepository userRepo;
	
	//this method is UPSERT --> update + insert --> if we want to update age--> this method do it by own
	//best example of polymorphism concept
	public void saveUser()
	{
		UserInfo info = new UserInfo();
		info.setId(104);
		info.setName("Gautam");
		info.setGender("Male");
		info.setAge(34);
		info.setCountry("Israel");
		userRepo.save(info);
		System.out.println("User Info Saved...");
	}
	public void saveUsers()
	{
		UserInfo u1 = new UserInfo();
		u1.setId(103);
		u1.setName("Rohit");
		u1.setGender("Male");
		u1.setAge(23);
		u1.setCountry("Uk");
		
		UserInfo u2 = new UserInfo();
		u2.setId(104);
		u2.setName("Gautam");
		u2.setGender("Male");
		u2.setAge(34);
		u2.setCountry("Israel");
		 
		userRepo.saveAll(Arrays.asList(u1,u2));
		System.out.println("User Info Saved...");
	}
	public void getUser(Integer id)
	{
		Optional<UserInfo> byId = userRepo.findById(id);
		if(byId.isPresent())
		{
			System.out.println(byId.get());
		}
		else
		{
			System.out.println("User with given id is not present");
		}
	}
	public void getUsersByIds()
	{
		List<Integer> idsList = Arrays.asList(101,102,103);
		Iterable<UserInfo> allById = userRepo.findAllById(idsList);
		allById.forEach(System.out::println);
	}
	public void getAllUsers()
	{
		//Iterable<UserInfo> all = userRepo.findAll();
		List<UserInfo> all = userRepo.findAll(Sort.by("age").descending());
		all.forEach(System.out::println);
	}
	public void getUsersPagination()
	{
		
		Integer pageNum = 1;//we will get from ui
		Integer pageSize = 2; //it is fixed --> how many data on one page 
		PageRequest pageRequest = PageRequest.of(pageNum-1,pageSize);
		Page<UserInfo> pageData = userRepo.findAll(pageRequest);
		List<UserInfo> usersList = pageData.getContent();
		usersList.forEach(System.out::println);
	}
	public void getUsersWithQBE()
	{
		UserInfo user = new UserInfo();
		user.setCountry("India");
		user.setGender("Male");
		//select * from user_info where country=? and gender=?
		//if user.setAge(20);
		//select * from user_info where country=? and gender=? and age=?
		Example<UserInfo> of = Example.of(user);
		List<UserInfo> all = userRepo.findAll(of);
		all.forEach(System.out::println);
	}
	public void getUserByGender()
	{
		userRepo.findByGender("Male");
	}
	
	public void getUserByCountry(String country)
	{
		List<UserInfo> byCountry = userRepo.findByCountry(country); 
		byCountry.forEach(System.out::println);
	}
	public void invokeCustomQueries()
	{
		List<UserInfo> sqlData = userRepo.getData();
		sqlData.forEach(System.out::println);
		
		List<UserInfo> hqlData = userRepo.getData1();
		hqlData.forEach(System.out::println);
		
	}
	public void deleteUserWithCustomQUery(Integer userId)
	{
		userRepo.deleteUserDQL(userId);
		
	}
}
