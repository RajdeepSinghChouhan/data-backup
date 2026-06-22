package in.ssf.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import in.ssf.booking.client.ProviderClient;
import in.ssf.booking.client.ServiceClient;
import in.ssf.booking.enums.BookingStatusEnum;
import in.ssf.booking.model.Booking;
import in.ssf.booking.repo.BookingRepo;
import in.ssf.event.dto.BookingCancelledEvent;
import in.ssf.event.dto.BookingCreatedEvent;

@Service
public class BookingService {

	@Autowired
	private BookingRepo bookingRepo;
	
	@Autowired
	private KafkaTemplate<String,Object> kafkaTemplate;
	
	@Autowired
	private ServiceClient serviceClient;
	
	@Autowired
	private ProviderClient providerClient;
	
	
	public String addBooking(Booking request,Long userId)
	{
		request.setUserId(userId);

		Long providerId =
		        serviceClient.getProviderIdByServiceId(
		                request.getServiceId());

		request.setProviderId(providerId);

		Booking booking = bookingRepo.save(request);
		
		BookingCreatedEvent event =
		        BookingCreatedEvent.builder()
		                .bookingId(booking.getId())
		                .userId(userId)
		                .title("Booking Confirmed")
		                .message("Your booking has been confirmed.")
		                .build();

		kafkaTemplate.send("Booking-Topic",event)
		 .whenComplete((res, ex) -> {
		        if (ex == null) {
		            System.out.println("SENT TO KAFKA SUCCESS");
		        } else {
		            System.out.println(" FAILED TO SEND");
		            ex.printStackTrace();
		        }
		 });
		return "Booking saved";
	}
	
	public List<Booking> getAllBookings()
	{
		return bookingRepo.findAll();
	}
	
	public List<Booking> getBookingOfUser(Long userId)
	{
		List<Booking> allBookingsOfUser = bookingRepo.findByUserId(userId);
		return allBookingsOfUser;
	}
	
	public List<Booking> getBookingOfProvider(Long userId)
	{
	    Long providerId = providerClient.getProviderIdByUserId(userId);

	    return bookingRepo.findByProviderId(providerId);
	} 
	
	//accept by provider
	public String acceptBooking(Long bookingId)
	{
		Booking booking = bookingRepo.findById(bookingId).orElseThrow(
				()-> new RuntimeException("No booking found for booking id "+bookingId));
		booking.setStatus(BookingStatusEnum.ACCEPTED);
		
		Booking save = bookingRepo.save(booking);
		
		BookingCreatedEvent event =
		        BookingCreatedEvent.builder()
		                .bookingId(booking.getId())
		                .userId(save.getUserId())
		                .title("Booking Accepted")
		                .message("Your booking has been Accepted.")
		                .build();

		kafkaTemplate.send("Booking-Topic",event);
		
		return "Booking ACCEPTED";
	}
	
	//rejected by provider
	public String rejectBooking(Long bookingId)
	{
		Booking booking = bookingRepo.findById(bookingId).orElseThrow(
				()-> new RuntimeException("No booking found for booking id "+bookingId));
		booking.setStatus(BookingStatusEnum.REJECTED);
		
		Booking save = bookingRepo.save(booking);
		
		BookingCreatedEvent event =
		        BookingCreatedEvent.builder()
		                .bookingId(booking.getId())
		                .userId(save.getUserId())
		                .title("Booking Rejected")
		                .message("Your booking has been Rejected.")
		                .build();

		kafkaTemplate.send("Booking-Topic",event);
		
		return "Booking REJECTED";
	}
	
	//cancel by user
	public String cancelBooking(Long bookingId)
	{
		Booking booking = bookingRepo.findById(bookingId).orElseThrow(
				()-> new RuntimeException("No booking found for booking id "+bookingId));
		booking.setStatus(BookingStatusEnum.CANCELLED);
		
		Booking save = bookingRepo.save(booking);
		
		BookingCancelledEvent event =
		        BookingCancelledEvent.builder()
		                .bookingId(booking.getId())
		                .userId(save.getUserId())
		                .title("Booking Cancelled")
		                .message("Your booking has been Cancelled.")
		                .build();

		kafkaTemplate.send("Booking-Topic",event);
		
		return "Booking CANCELLED";
	}
	
	//complete marked by provider
	public String completeBooking(Long bookingId)
	{
		Booking booking = bookingRepo.findById(bookingId).orElseThrow(
				()-> new RuntimeException("No booking found for booking id "+bookingId));
		
		booking.setStatus(BookingStatusEnum.COMPLETED);
		
		Booking save = bookingRepo.save(booking);
		
		BookingCreatedEvent event =
		        BookingCreatedEvent.builder()
		                .bookingId(booking.getId())
		                .userId(save.getUserId())
		                .title("Booking Completed")
		                .message("Your booking has been Completed.")
		                .build();

		kafkaTemplate.send("Booking-Topic",event);
		
		return "Booking COMPLETED";
	}
}

