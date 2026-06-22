//package in.ssf.notification.consumer;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import in.ssf.event.dto.BookingCancelledEvent;
//import in.ssf.notification.service.NotificationService;
//import lombok.RequiredArgsConstructor;
//
//@Component
//@RequiredArgsConstructor
//public class BookingCancelledConsumer {
//
//    private final NotificationService notificationService;
//
//    
//    @KafkaListener(topics = "Booking-Topic",groupId = "notification-group")
//    public void consume(BookingCancelledEvent  event) {
//
//    		System.out.println("🔥 RAW MESSAGE RECEIVED");
//
//        System.out.println("TITLE: " + event.getTitle());
//
//        //notificationService.handleBookingCancelled(event);
//    }
//    
////    @KafkaListener(topics = "Booking-Topic",groupId = "notification-group")
////    public void consume(String  msg) {
////
////    		System.out.println("🔥 RAW MESSAGE RECEIVED");
////        System.out.println(msg);
////
////        try {
////
////            BookingCancelledEvent event =
////            		objectMapper.readValue(msg, BookingCancelledEvent.class);
////
////            System.out.println("TITLE: " + event.getTitle());
////
//////            notificationService.handleBookingCancelled(event);
////
////        } catch (Exception e) {
////            System.out.println("❌ JSON PARSE FAILED");
////            e.printStackTrace();
////        }
////
////    }
//}