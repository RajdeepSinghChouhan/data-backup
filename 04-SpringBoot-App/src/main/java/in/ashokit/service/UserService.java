package in.ashokit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import in.ashokit.Dao.IUserDao;

@Service
@Scope("prototype")
public class UserService {
	
	@Autowired   //its called field injection
	@Qualifier("oracle")
	private IUserDao userDao;
	
	public void printName(int id){
		
		String name = userDao.findById(id);
		System.out.println(name);
	}
}











//for constructor --- if only one constructor is there so we don't need to write @Autowired
//	public UserService(UserDao userDao)
//	{
//		System.out.println("*** UserService param :: Constructor");
//		this.userDao = userDao;
//	}
//@Autowired is used to tell IOC container to use constructor or setter for dependency injection

//	@Autowired
//	public void setUserDao(UserDao userDao)
//	{
//		System.out.println("setUserDao() method Called");
//		this.userDao = userDao;
//	}