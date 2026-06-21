package in.ashokit.Dao;

import org.springframework.stereotype.Repository;

@Repository("oracle")
public class OracleUserDaoImpl implements IUserDao{

	public OracleUserDaoImpl() {
		System.out.println("OracleUserDaoImpl :: Constructore");
	}
	public String findById(int id)
	{
		if(id==100)
		{
			return "Raju from oracle";
		}
		else
		{
			return "Rani from oracle";
		}
	}
}
