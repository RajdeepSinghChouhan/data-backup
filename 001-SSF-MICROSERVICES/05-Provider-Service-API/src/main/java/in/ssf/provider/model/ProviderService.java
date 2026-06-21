package in.ssf.provider.model;

import org.hibernate.annotations.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="provider_service")
public class ProviderService {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;
	
	@Column(unique=true,nullable=false)
	public Long userId;
	
	@Column(nullable=false)
	public String businessName;
	
	@Column(nullable=false)
	public String description;
	
	@Column(nullable=false)
	public String experience;
	
	@Column(name = "category_id", insertable = false, updatable = false)
	@Generated
	public Integer categoryId;
	
	public Double rating;
	
	@Column(nullable=false)
	public boolean verified = false;
}
