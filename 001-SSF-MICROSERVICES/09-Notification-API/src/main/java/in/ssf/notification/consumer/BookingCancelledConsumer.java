package in.ssf.notification.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import in.ssf.notification.dto.BookingCancelledEvent;
import in.ssf.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookingCancelledConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "Booking-Topic",groupId = "notification-group")
    public void consume(BookingCancelledEvent event) {

        notificationService.handleBookingCancelled(event);

    }
}