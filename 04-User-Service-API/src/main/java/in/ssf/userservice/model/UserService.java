package in.ssf.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="users_service")
public class UserService {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;
	
	@Column(unique=true,nullable=false)
	public String username;
	
	@Column(nullable=false)
	public String fullName;
	
	@Column(nullable=false)
	public String email;
	
	@Column(nullable=false)
	public Long phone;
	
	@Column(nullable=false)
	public String address;
	
	public String profileImage;
}
