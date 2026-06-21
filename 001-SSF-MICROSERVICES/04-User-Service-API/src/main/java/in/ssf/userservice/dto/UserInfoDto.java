package in.ssf.userservice.dto;

import lombok.Data;

@Data
public class UserInfoDto {

	public String username;
	public String fullName;
	public String email;
	public Long phone;
	public String address;
	public String profileImage;
}
