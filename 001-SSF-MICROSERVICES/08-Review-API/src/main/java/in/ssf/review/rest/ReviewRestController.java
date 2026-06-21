package in.ssf.review.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ssf.review.dto.ReviewRequest;
import in.ssf.review.dto.ReviewResponse;
import in.ssf.review.service.ReviewService;

@RestController
@RequestMapping("/reviews")
public class ReviewRestController
{
	@Autowired
    private ReviewService service;

	
	
	@GetMapping("/test")
	public String test() {
	    return "Review API Working";
	}
	
	
    //add review by user
    @PostMapping("/data")
    public ResponseEntity<ReviewResponse> createReview(@RequestHeader("X-User-Id")Long userId,
    			@RequestBody ReviewRequest request)
    {
        return ResponseEntity.ok(service.createReview(userId,request));
    }
    
    //get provider review
    @GetMapping("/provider/{providerId}")
    public ResponseEntity<List<ReviewResponse>> getProviderReviews(@PathVariable Long providerId)
    {
    	return ResponseEntity.ok(service.getReviewForProvider(providerId));
    }
    
    //get user review
    @GetMapping("/my")
    public ResponseEntity<List<ReviewResponse>> getUserReviews(@RequestHeader("X-User-Id")Long userId)
    {
    	return ResponseEntity.ok(service.getReviewForUser(userId));
    }
    
    
    //get review of particular service
    @GetMapping("/service/{serviceId}")
    public ResponseEntity<List<ReviewResponse>> getServiceReview(@PathVariable Long serviceId)
    {
    	return ResponseEntity.ok(service.getReviewsOfService(serviceId));
    }
    
    //update review by user 
    @PutMapping("/update/{reviewId}")
    public ResponseEntity<ReviewResponse> updateReview(@RequestHeader("X-User-Id")Long userId,
    						   @PathVariable Long reviewId,
    						   @RequestBody ReviewRequest request)
    {
    	return ResponseEntity.ok(service.updateReviewByReviewId(reviewId, userId, request));	
    }
    
    @DeleteMapping("/delete/{reviewId}")
    public ResponseEntity<String> deleteReview( @RequestHeader("X-User-Id") Long userId,
            									@PathVariable Long reviewId)
    {
        service.delteReview(reviewId,userId);
        return ResponseEntity.ok("Review Deleted");
    }
    
    
    @GetMapping("/provider/{providerId}/average-rating")
    public ResponseEntity<Double> getAverageRating(@PathVariable Long providerId)
    {
        return ResponseEntity.ok(service.getAverageRating(providerId));
    }
    
    
    @GetMapping("/provider/{providerId}/count")
    public ResponseEntity<Long> getReviewCount(@PathVariable Long providerId)
    {
        return ResponseEntity.ok(service.getReviewCount(providerId));
    }
}
