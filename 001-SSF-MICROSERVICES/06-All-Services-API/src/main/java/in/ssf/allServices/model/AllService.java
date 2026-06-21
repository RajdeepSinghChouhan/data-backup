package in.ssf.allServices.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="allservices")
public class AllService {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true,nullable=false)
    private String title;
	
	@Column(nullable=false)
    private String description;
	
	@Column(nullable=false)
    private Double price;

    @Column(unique=true,nullable=false)
    private Long categoryId;
    
    @Column(unique=true,nullable=false)
    private Long providerId;

    
    private Boolean available = true;

    
    private LocalDateTime createdAt;
}
