package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import in.ashokit.modal.User;
@Service
public class DatabaseInserterService 
{
	@Autowired
	private JdbcTemplate jdbcTemplate;
	public void insertAllData(List<User> users) 
	{
		String sql = "insert into users values(?,?,?)";
		int count = 0;
		for(User user : users)
		{
			jdbcTemplate.update(sql,user.getId(),user.getName(),user.getLocation());
			count++;
		}
		System.out.println(count+" rows Inserted successfully..!");
    }
}
