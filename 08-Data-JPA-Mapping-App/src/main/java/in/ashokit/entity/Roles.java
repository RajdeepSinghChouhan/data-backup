package in.ashokit.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Roles {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	private Integer roleId;
	private String name;
	private String status;
	
	@ManyToMany
	@JoinTable(name="user_roles" ,
	joinColumns = @JoinColumn(name="role_id"),
	inverseJoinColumns= @JoinColumn(name="user_id"))
	private List<User> user;

	public Integer getRoleId() {
		return roleId;
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<User> getUser() {
		return user;
	}

	public void setUser(List<User> user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Roles [roleId=" + roleId + ", name=" + name + ", status=" + status + ", user=" + user + "]";
	}
	
	
	
	
	
}
