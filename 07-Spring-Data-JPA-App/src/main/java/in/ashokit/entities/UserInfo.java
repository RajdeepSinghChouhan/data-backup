package in.ashokit.entities;

import jakarta.persistence.Id; 

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="user_info")
public class UserInfo {
	
	@Id
	private Integer id;
	private String name;
	private String gender;
	private Integer age;
	private String country;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	@Override
	public String toString() {
		return "UserInfo [id=" + id + ", name=" + name + ", gender=" + gender + ", age=" + age + ", country=" + country
				+ "]";
	}
	
}
