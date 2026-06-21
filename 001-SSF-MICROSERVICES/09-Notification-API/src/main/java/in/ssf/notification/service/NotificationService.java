package in.ssf.notification.service;

import java.util.List;

import in.ssf.notification.dto.BookingCancelledEvent;
import in.ssf.notification.dto.BookingCreatedEvent;
import in.ssf.notification.dto.PasswordResetEvent;
import in.ssf.notification.dto.ReviewCreatedEvent;
import in.ssf.notification.model.Notification;

public interface NotificationService {

    void handleBookingCreated(BookingCreatedEvent event);

    void handleBookingCancelled(BookingCancelledEvent event);

    void handleReviewCreated(ReviewCreatedEvent event);

    void handlePasswordReset(PasswordResetEvent event);


    List<Notification> getNotificationsByUserId(Long userId);

    long getUnreadCount(Long userId);

    void markAsRead(Long notificationId);

    void deleteNotification(Long notificationId);

    void retryFailedNotifications();

}