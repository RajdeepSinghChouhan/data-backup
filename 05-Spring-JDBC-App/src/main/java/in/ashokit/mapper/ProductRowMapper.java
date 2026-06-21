package in.ashokit.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.ashokit.pojo.Product;



public class ProductRowMapper implements RowMapper<Product> {
		@Override
		public Product mapRow(ResultSet rs,int rowNum) throws SQLException{
			
			System.out.println("mapRow() called");
			
			Product p = new Product();
			
			p.setProduct_id(rs.getInt("product_id"));
			p.setProduct_name(rs.getString("product_name"));
			p.setProduct_price(rs.getDouble("product_price"));
			
			return p;
		}
}
