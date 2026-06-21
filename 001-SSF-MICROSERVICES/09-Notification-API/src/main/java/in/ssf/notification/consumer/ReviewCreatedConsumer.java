package in.ssf.notification.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import in.ssf.notification.dto.ReviewCreatedEvent;
import in.ssf.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ReviewCreatedConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "Review-Topic",groupId = "notification-group")
    public void consume(ReviewCreatedEvent event) {

        notificationService.handleReviewCreated(event);

    }

}