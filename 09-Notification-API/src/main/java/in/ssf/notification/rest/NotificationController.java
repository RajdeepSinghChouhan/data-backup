package in.ssf.notification.rest;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ssf.notification.model.Notification;
import in.ssf.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>>
    getNotificationsByUserId(@PathVariable Long userId) {

        return ResponseEntity.ok(
                notificationService.getNotificationsByUserId(userId));
    }


    @GetMapping("/user/{userId}/unread-count")
    public ResponseEntity<Long>
    getUnreadCount(@PathVariable Long userId) {

        return ResponseEntity.ok(
                notificationService.getUnreadCount(userId));
    }


    @PutMapping("/{id}/read")
    public ResponseEntity<String>
    markAsRead(@PathVariable Long id) {

        notificationService.markAsRead(id);

        return ResponseEntity.ok("Notification marked as read");
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteNotification(@PathVariable Long id) {

        notificationService.deleteNotification(id);

        return ResponseEntity.ok("Notification deleted");
    }


    @PostMapping("/retry-failed")
    public ResponseEntity<String>
    retryFailedNotifications() {

        notificationService.retryFailedNotifications();

        return ResponseEntity.ok("Retry process completed");
    }

}
