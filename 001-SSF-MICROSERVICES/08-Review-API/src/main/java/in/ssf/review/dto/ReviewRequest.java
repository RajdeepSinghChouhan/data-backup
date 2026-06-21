package in.ssf.review.dto;

import lombok.Data;

@Data
public class ReviewRequest
{
    private Long serviceId;

    private Integer rating;

    private String comment;
}