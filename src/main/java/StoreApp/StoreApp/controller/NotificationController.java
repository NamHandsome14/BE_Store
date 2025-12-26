package StoreApp.StoreApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import StoreApp.StoreApp.entity.ReceiverRole;
import StoreApp.StoreApp.model.notification.NotificationResponse;
import StoreApp.StoreApp.service.NotificationService;

@RestController
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/api/notifications")
    public ResponseEntity<?> getNotifications(@RequestParam String receiverId, @RequestParam String role) {
        try {
            ReceiverRole receiverRole = ReceiverRole.valueOf(role.toUpperCase());
            List<NotificationResponse> responses = notificationService.getNotifications(receiverId, receiverRole);
            return new ResponseEntity<>(responses, HttpStatus.OK);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>("Invalid role", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/api/notifications/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        try {
            notificationService.markAsRead(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception ex) {
            return new ResponseEntity<>("Notification not found", HttpStatus.NOT_FOUND);
        }
    }
}