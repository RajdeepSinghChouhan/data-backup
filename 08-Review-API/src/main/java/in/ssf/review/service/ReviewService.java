package in.ssf.review.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import in.ssf.event.dto.ReviewCreatedEvent;
import in.ssf.event.dto.ReviewRequest;
import in.ssf.event.dto.ReviewResponse;
import in.ssf.review.client.ServiceClient;
import in.ssf.review.model.Review;
import in.ssf.review.repo.ReviewRepository;

@Service
public class ReviewService
{
	@Autowired
    private  ReviewRepository repository;

	@Autowired
	private KafkaTemplate<String,ReviewCreatedEvent> kafkaTemplate;
	
	@Autowired
    private  ServiceClient serviceClient;

    public ReviewResponse createReview(Long userId,ReviewRequest request)
    {
        Long providerId = serviceClient.getProviderIdByServiceId(request.getServiceId());

        Review review = Review.builder()
                        .userId(userId)
                        .providerId(providerId)
                        .serviceId(request.getServiceId())
                        .rating(request.getRating())
                        .comment(request.getComment())
                        .createdAt(LocalDateTime.now())
                        .build();
        
        if(request.getRating() < 1 || request.getRating() > 5)
        {
            throw new RuntimeException(
                    "Rating must be between 1 and 5");
        }

        Optional<Review> existing =
        		repository
        		.findByUserIdAndServiceId(
        		        userId,
        		        request.getServiceId());
        if(existing.isPresent())
        {
        	throw new RuntimeException("Review already exists");
        }
        
        Review save = repository.save(review);
        
        //sending message to kafka 
        ReviewCreatedEvent event = ReviewCreatedEvent.builder()
                .providerId(providerId)
                .userId(userId)
                .title("Review Saved")
                .message("Your Review is successful added")
                .build();
        
        kafkaTemplate.send("Review-Topic",event)
        .whenComplete((res, ex) -> {
	        if (ex == null) {
	            System.out.println("SENT TO KAFKA SUCCESS");
	        } else {
	            System.out.println(" FAILED TO SEND");
	            ex.printStackTrace();
	        }
	 });

        return map(save);
    }

    private ReviewResponse map(
            Review review)
    {
        return ReviewResponse.builder()
                .reviewId(review.getReviewId())
                .userId(review.getUserId())
                .providerId(review.getProviderId())
                .serviceId(review.getServiceId())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }
    
    public List<ReviewResponse> getReviewForProvider(Long providerId)
    {
    	List<Review> byProviderId = repository.findByProviderId(providerId);
    	List<ReviewResponse> list = new ArrayList<>();
    	for(Review review : byProviderId)
    	{
    		ReviewResponse map = map(review);
    		list.add(map);
    	}
    	return list;
    }
    
    public List<ReviewResponse> getReviewForUser(Long userId)
    {
    	List<Review> byUserId = repository.findByUserId(userId);
    	List<ReviewResponse> list = new ArrayList<>();
    	for(Review review : byUserId)
    	{
    		ReviewResponse map = map(review);
    		list.add(map);
    	}
    	return list;
    }
    
    public List<ReviewResponse> getReviewsOfService(Long serviceId)
    {
    	List<Review> byServiceId = repository.findByServiceId(serviceId);
    	List<ReviewResponse> list = new ArrayList<>();
    	for(Review review : byServiceId)
    	{
    		ReviewResponse map = map(review);
    		list.add(map);
    	}
    	return list;
    }
    
//    updateReview
    public ReviewResponse updateReviewByReviewId(Long reviewId,Long userId,ReviewRequest request)
    {
    	Review review = repository.findById(reviewId).orElseThrow
    			( ()-> new RuntimeException("No Review Found For ReviewId "+reviewId));
    	Review editedReview;
    	if(review.getUserId().equals(userId))
    	{
    		if(request.getRating() < 1 || request.getRating() > 5)
    		{
    		    throw new RuntimeException(
    		            "Rating must be between 1 and 5");
    		}
    		review.setComment(request.getComment());
    		review.setRating(request.getRating());
    		editedReview = repository.save(review);
    		
    		Review save = repository.save(review);
            
            
            ReviewCreatedEvent event = ReviewCreatedEvent.builder()
                    .providerId(save.getProviderId())
                    .userId(userId)
                    .title("Review updated")
                    .message("Your Review is successful updated")
                    .build();
            
            //message sent to the kafka where topic name is Review-Topic and data is event 
            kafkaTemplate.send("Review-Topic",event);
    	}
    	else
    	{
    		throw new RuntimeException("No Review Match To Update ");
    	}
    	
		return map(editedReview);
    }
    
    //Delete Review
    public String delteReview(Long userId,Long reviewId)
    {
    	Review review = repository.findById(reviewId).orElseThrow
    			( ()-> new RuntimeException("No Review Found For ReviewId "+reviewId));
    	
    	if(!review.getUserId().equals(userId))
    	{
    		throw new RuntimeException("No Review Match To Delete");
    	}
    	repository.delete(review);
    	
    	Review save = repository.save(review);
        
        
        ReviewCreatedEvent event = ReviewCreatedEvent.builder()
                .providerId(save.getProviderId())
                .userId(userId)
                .title("Review Deleted")
                .message("Your Review is successful Deleted")
                .build();
        
        //message sent to the kafka where topic name is Review-Topic and data is event 
        kafkaTemplate.send("Review-Topic",event);
        
    	return "Review Delted";
    	
    }
    
    public Double getAverageRating(Long providerId)
    {
        List<Review> reviews =
                repository.findByProviderId(providerId);

        if(reviews.isEmpty())
        {
            return 0.0;
        }

        double total = 0;

        for(Review review : reviews)
        {
            total += review.getRating();
        }

        return total / reviews.size();
    }
    
    public Long getReviewCount(Long providerId)
    {
        List<Review> reviews = repository.findByProviderId(providerId);

        return (long) reviews.size();
    }
}