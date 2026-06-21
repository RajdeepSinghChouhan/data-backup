package in.ssf.notification.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import in.ssf.notification.dto.BookingCreatedEvent;
import in.ssf.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookingCreatedConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "Booking-Topic",groupId = "notification-group")
    public void consume(BookingCreatedEvent event) {

        System.out.println("Booking Created Event Received");

        System.out.println("The mesage receved by kafka is "+event.getMessage());
        notificationService.handleBookingCreated(event);
    }

}