package StoreApp.StoreApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import StoreApp.StoreApp.entity.Notification;
import StoreApp.StoreApp.entity.ReceiverRole;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByReceiverIdAndReceiverRoleOrderByCreatedAtDesc(String receiverId, ReceiverRole receiverRole);
}