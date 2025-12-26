package StoreApp.StoreApp.model.notification;

import java.time.LocalDateTime;

import StoreApp.StoreApp.entity.ReceiverRole;
import lombok.Data;

@Data
public class NotificationResponse {
    private Long id;
    private String receiverId;
    private ReceiverRole receiverRole;
    private String title;
    private String content;
    private Integer orderId;
    private Boolean isRead;
    private LocalDateTime createdAt;
}