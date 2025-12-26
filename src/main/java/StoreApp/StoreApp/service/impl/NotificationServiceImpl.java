package StoreApp.StoreApp.service.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import StoreApp.StoreApp.entity.Notification;
import StoreApp.StoreApp.entity.Order;
import StoreApp.StoreApp.entity.ReceiverRole;
import StoreApp.StoreApp.model.notification.NotificationResponse;
import StoreApp.StoreApp.repository.NotificationRepository;
import StoreApp.StoreApp.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final String ADMIN_RECEIVER_ID = "admin";

    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    @Transactional
    public Notification createAdminNewOrderNotification(Order order) {
        try {
            Notification notification = new Notification();
            notification.setReceiverId(ADMIN_RECEIVER_ID);
            notification.setReceiverRole(ReceiverRole.ADMIN);
            notification.setTitle("New Order");
            notification.setContent("New order #" + order.getId() + " waiting for confirmation");
            notification.setOrder(order);
            return notificationRepository.save(notification);
        } catch (Exception e) {
            System.err.println("Error saving notification: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Cause: " + e.getCause().getMessage());
            }
            throw e;
        }
    }

    @Override
    @Transactional
    public Notification createUserConfirmedOrderNotification(Order order) {
        if (order.getUser() == null || order.getUser().getId() == null) {
            throw new IllegalStateException("Order does not have an associated user");
        }
        Notification notification = new Notification();
        notification.setReceiverId(order.getUser().getId());
        notification.setReceiverRole(ReceiverRole.USER);
        notification.setTitle("Order Confirmed");
        notification.setContent("Your order #" + order.getId() + " has been confirmed");
        notification.setOrder(order);
        return notificationRepository.save(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotifications(String receiverId, ReceiverRole role) {
        return notificationRepository
                .findByReceiverIdAndReceiverRoleOrderByCreatedAtDesc(receiverId, role)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Notification not found"));
        notification.setIsRead(true);
        notificationRepository.save(notification);
    }

    private NotificationResponse toResponse(Notification n) {
        NotificationResponse response = new NotificationResponse();
        response.setId(n.getId());
        response.setReceiverId(n.getReceiverId());
        response.setReceiverRole(n.getReceiverRole());
        response.setTitle(n.getTitle());
        response.setContent(n.getContent());
        response.setOrderId(n.getOrder() != null ? n.getOrder().getId() : null);
        response.setIsRead(Boolean.TRUE.equals(n.getIsRead()));
        response.setCreatedAt(n.getCreatedAt());
        return response;
    }
}