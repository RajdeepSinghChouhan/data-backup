package in.ashokit.dto;

import lombok.Data;

@Data
public class User {

	private String uname;
	private String email;
	private Long phno;
	public String getUname() {
		return uname;
	}
	@Override
	public String toString() {
		return "User [uname=" + uname + ", email=" + email + ", phno=" + phno + "]";
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getPhno() {
		return phno;
	}
	public void setPhno(Long phno) {
		this.phno = phno;
	}
	
}
