package in.ashokit.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.ashokit.mapper.ProductRowMapper;
import in.ashokit.pojo.Product;

@Repository
public class ProductRepository {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	 
	public int save(Product p)
	{
		String sql = "insert into product values(?,?,?)";
		//for insert update and delete --->  jdbcTemplate.update
		return jdbcTemplate.update(sql,p.getProduct_id(),p.getProduct_name(),p.getProduct_price());
	}
	
	public int update(Product p)
	{
		String sql = "update product set name=? , city=? where id=?";
		//for insert update and delete --->  jdbcTemplate.update
		return jdbcTemplate.update(sql,p.getProduct_id(),p.getProduct_name(),p.getProduct_price());
	}
	
	public void delete(Integer id)
	{
		String sql = "delete from product where id=?";
		jdbcTemplate.update(sql,id);
	}
	
	public Product findById(Integer id)
	{
		String sql = "select * from product where id = ?";
		//for only one row  --->  jdbcTemplate.queryForObject
		return jdbcTemplate.queryForObject(sql,new ProductRowMapper(), id);
	}
	
	public List<Product> findAll()
	{
		String sql = "select * from product";
		//for all the rows ----> jdbcTemplate.query
		return jdbcTemplate.query(sql, new ProductRowMapper());
	}
}
