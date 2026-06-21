package in.ashokit.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.ashokit.mapper.StudentRowMapper;
import in.ashokit.pojo.Student;

@Repository
public class StudentRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	 
	public int save(Student s)
	{
		String sql = "insert into student values(?,?,?)";
		//for insert update and delete --->  jdbcTemplate.update
		return jdbcTemplate.update(sql,s.getId(),s.getName(),s.getCity());
	}
	
	public int update(Student s)
	{
		String sql = "update student set name=? , city=? where id=?";
		//for insert update and delete --->  jdbcTemplate.update
		return jdbcTemplate.update(sql,s.getName(),s.getCity(),s.getId());
	}
	
	public void delete(Integer id)
	{
		String sql = "delete from student where id=?";
		jdbcTemplate.update(sql,id);
	}
	
	public Student findById(Integer id)
	{
		String sql = "select * from student where id = ?";
		//for only one row  --->  jdbcTemplate.queryForObject
		return jdbcTemplate.queryForObject(sql,new StudentRowMapper(), id);
	}
	
	public List<Student> findAll()
	{
		String sql = "select * from student";
		//for all the rows ----> jdbcTemplate.query
		return jdbcTemplate.query(sql, new StudentRowMapper());
	}
}
