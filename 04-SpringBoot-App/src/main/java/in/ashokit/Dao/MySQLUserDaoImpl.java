package in.ashokit.Dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository("mysql")
@Primary
public class MySQLUserDaoImpl implements IUserDao{

	public MySQLUserDaoImpl() 
	{
		System.out.println("*** MySQLUserDaoImpl :: Constructore");		
	}
	public String findById(int id)
	{
		if(id==100)
		{
			return "Raju from MySQL";
		}
		else
		{
			return "Rani from MySQL";
		}
	}

}
