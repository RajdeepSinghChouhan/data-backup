package in.ssf.booking.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ssf.booking.model.Booking;
import in.ssf.booking.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingRestController {

	@Autowired
	private BookingService service;
	
	@PostMapping("/data")
	public String addBooking(@RequestBody Booking request,@RequestHeader("X-User-Id") Long userId)
	{
		return service.addBooking(request,userId);
	}
	
	@GetMapping("/allBooking")
	public List<Booking> getAllBooking()
	{
		return service.getAllBookings();
	}
	
	@GetMapping("/userBooking")
	public List<Booking> getBookingsOfUser(@RequestHeader("X-User-Id") Long userId)
	{
		return service.getBookingOfUser(userId);
	}
                                                                                                       
	@GetMapping("/providerBooking")                                                                    
	public List<Booking> getBookingsOfProvider(@RequestHeader("X-User-Id") Long userId)
	{
		return service.getBookingOfProvider(userId);
	}
	
	@PutMapping("/{id}/accept")
	public String acceptBooking(@PathVariable Long bookingId)
	{
		return service.acceptBooking(bookingId);
	}
	
	@PutMapping("/{id}/reject")
	public String rejectBooking(@PathVariable Long bookingId)
	{
		return service.rejectBooking(bookingId);
	}
	
	@PutMapping("/{id}/cancel")
	public String cancelBooking(@PathVariable Long bookingId)
	{
		return service.cancelBooking(bookingId);
	}
	
	@PutMapping("/{id}/completed")
	public String completedBooking(@PathVariable Long bookingId)
	{
		return service.completeBooking(bookingId);
	}
}
