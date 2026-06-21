package in.ashokit.beans;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import in.ashokit.dto.Customer;

public class App {
	
	public static void main(String[] args) throws Exception
	{
		App a = new App();
//		a.convertJavaToJson();
		a.convertJsonToJava(); 
	}
	public void convertJavaToJson() throws Exception
	{
		Customer c1 = new Customer();
		c1.setId(101);
		c1.setName("Rajdeep");
		c1.setPhno(1234567891l);
		//Serialization
		ObjectMapper mapper = new ObjectMapper();
		mapper.writeValue(new File("customer.json"), c1);
	}
	public void convertJsonToJava() throws Exception
	{
		ObjectMapper mapper = new ObjectMapper();
		//De-Serialization
		Customer customer = mapper.readValue(new File("customer.json"), Customer.class);
		System.out.println(customer);
	}
}
