package in.ashokit.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.ashokit.pojo.Student;

public class StudentRowMapper implements RowMapper<Student>{
	
	//internally called by jdbcTemplate 
	@Override
	public Student mapRow(ResultSet rs,int rowNum) throws SQLException{
		
		System.out.println("mapRow() called");
		
		Student s = new Student();
		
		s.setId(rs.getInt("id"));
		s.setName(rs.getString("name"));
		s.setCity(rs.getString("city"));
		
		return s;
	}

}
