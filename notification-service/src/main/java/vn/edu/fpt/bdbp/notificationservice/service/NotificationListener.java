package vn.edu.fpt.bdbp.notificationservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate; // Thêm import này
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.notificationservice.entity.Notification;
import vn.edu.fpt.bdbp.notificationservice.repository.NotificationRepository;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationListener {

    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate; // Tiêm template WebSocket vào

    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void consumeNotificationEvent(Map<String, Object> eventData) {
        log.info("📩 Nhận sự kiện từ Kafka, đang chuẩn bị đẩy lên WebSocket...");

        try {
            // 1. Lưu vào Database như cũ
            Notification notification = Notification.builder()
                    .title((String) eventData.get("title"))
                    .message((String) eventData.get("message"))
                    .isRead(false)
                    .createdAt(LocalDateTime.now())
                    .build();

            Notification savedNotify = notificationRepository.save(notification);

            // 2. BẮN TIN LÊN WEBSOCKET (REAL-TIME)
            // Client (React) sẽ lắng nghe ở địa chỉ: /topic/notifications
            messagingTemplate.convertAndSend("/topic/notifications", savedNotify);

            log.info("🚀 Đã đẩy thông báo tới Client qua WebSocket thành công!");

        } catch (Exception e) {
            log.error("❌ Lỗi xử lý WebSocket: {}", e.getMessage());
        }
    }
}