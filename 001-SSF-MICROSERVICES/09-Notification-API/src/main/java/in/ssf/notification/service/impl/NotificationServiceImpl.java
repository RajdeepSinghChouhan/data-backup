
package in.ssf.notification.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ssf.notification.client.UserClient;
import in.ssf.notification.dto.BookingCancelledEvent;
import in.ssf.notification.dto.BookingCreatedEvent;
import in.ssf.notification.dto.PasswordResetEvent;
import in.ssf.notification.dto.ReviewCreatedEvent;
import in.ssf.notification.dto.UserDto;
import in.ssf.notification.enums.NotificationStatus;
import in.ssf.notification.enums.NotificationType;
import in.ssf.notification.model.Notification;
import in.ssf.notification.repo.NotificationRepository;
import in.ssf.notification.service.EmailService;
import in.ssf.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailService emailService;

    @Autowired
    private final UserClient userClient;
    
    @Override
    public void handleBookingCreated(BookingCreatedEvent event) {

    	  // 1. FETCH USER
        UserDto user = userClient.getUserById(event.getUserId());

        String email = user.getEmail();
        
        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .email(email)
                .title(event.getTitle())
                .message(event.getMessage())
                .type(NotificationType.EMAIL)
                .status(NotificationStatus.PENDING)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        try {

            emailService.sendEmail(
                    event.getEmail(),
                    event.getTitle(),
                    event.getMessage());

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

        } catch (Exception e) {

            notification.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(notification);
    }

    @Override
    public void handleBookingCancelled(BookingCancelledEvent event) {

  	  // 1. FETCH USER
        UserDto user = userClient.getUserById(event.getUserId());

        String email = user.getEmail();
        
        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .email(email)
                .title(event.getTitle())
                .message(event.getMessage())
                .type(NotificationType.EMAIL)
                .status(NotificationStatus.PENDING)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        try {

            emailService.sendEmail(
                    event.getEmail(),
                    event.getTitle(),
                    event.getMessage());

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

        } catch (Exception e) {

            notification.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(notification);

    }

    @Override
    public void handleReviewCreated(ReviewCreatedEvent event) {

    	// 1. FETCH USER
        UserDto user = userClient.getUserById(event.getUserId());

        String email = user.getEmail();
        
        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .email(email)
                .title(event.getTitle())
                .message(event.getMessage())
                .type(NotificationType.EMAIL)
                .status(NotificationStatus.PENDING)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        try {

            emailService.sendEmail(
                    event.getEmail(),
                    event.getTitle(),
                    event.getMessage());

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

        } catch (Exception e) {

            notification.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(notification);

    }

    @Override
    public void handlePasswordReset(PasswordResetEvent event) {

        String body = "Your OTP is : " + event.getOtp();
        
        // 1. FETCH USER
        UserDto user = userClient.getUserById(event.getUserId());

        String email = user.getEmail();

        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .email(email)
                .title(event.getTitle())
                .message(body)
                .type(NotificationType.EMAIL)
                .status(NotificationStatus.PENDING)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        try {

            emailService.sendEmail(
                    event.getEmail(),
                    event.getTitle(),
                    body);

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

        } catch (Exception e) {

            notification.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(notification);
    }
    
    @Override
    public List<Notification> getNotificationsByUserId(Long userId) {

        return notificationRepository.findByUserId(userId);

    }
    
    @Override
    public long getUnreadCount(Long userId) {

        return notificationRepository.countByUserIdAndIsReadFalse(userId);

    }
    
    @Override
    public void markAsRead(Long notificationId) {

        Notification notification = notificationRepository
                .findById(notificationId)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        notification.setIsRead(true);

        notificationRepository.save(notification);

    }
    
    @Override
    public void deleteNotification(Long notificationId) {

        notificationRepository.deleteById(notificationId);

    }
    
    @Override
    public void retryFailedNotifications() {

        List<Notification> failedNotifications =
                notificationRepository.findByStatus(NotificationStatus.FAILED);

        for (Notification notification : failedNotifications) {

            try {

                emailService.sendEmail(
                        notification.getEmail(),
                        notification.getTitle(),
                        notification.getMessage());

                notification.setStatus(NotificationStatus.SENT);
                notification.setSentAt(LocalDateTime.now());

                notificationRepository.save(notification);

            } catch (Exception e) {

                System.out.println("Retry failed");

            }

        }

    }

}