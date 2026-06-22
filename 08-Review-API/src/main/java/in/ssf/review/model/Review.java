package in.ssf.review.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "reviews")
public class Review 
{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    private Long userId;

	@Column(nullable=false)
    private Long providerId;

	@Column(nullable=false)
    private Long serviceId;

	@Column(nullable=false)
    private Integer rating;

	@Column(nullable=false)
    private String comment;

    private LocalDateTime createdAt = LocalDateTime.now();
}
