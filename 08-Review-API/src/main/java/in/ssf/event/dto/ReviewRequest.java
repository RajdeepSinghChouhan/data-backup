package in.ssf.event.dto;

import lombok.Data;

@Data
public class ReviewRequest
{
    private Long serviceId;

    private Integer rating;

    private String comment;
}