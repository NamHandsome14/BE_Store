package StoreApp.StoreApp.service;

import java.util.List;

import StoreApp.StoreApp.entity.Notification;
import StoreApp.StoreApp.entity.Order;
import StoreApp.StoreApp.entity.ReceiverRole;
import StoreApp.StoreApp.model.notification.NotificationResponse;

public interface NotificationService {
    Notification createAdminNewOrderNotification(Order order);

    Notification createUserConfirmedOrderNotification(Order order);

    List<NotificationResponse> getNotifications(String receiverId, ReceiverRole role);

    void markAsRead(Long id);
}