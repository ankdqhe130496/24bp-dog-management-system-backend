package vn.edu.fpt.bdbp.notificationservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.notificationservice.dto.NotificationEvent; // Import DTO đã tạo
import vn.edu.fpt.bdbp.notificationservice.entity.Notification;
import vn.edu.fpt.bdbp.notificationservice.repository.NotificationRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationListener {

    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate;

    // Đổi tên topic cho đồng bộ với Vet-Service và dùng DTO thay vì Map
    @KafkaListener(topics = "vet-notifications", groupId = "notification-group")
    public void consumeNotificationEvent(NotificationEvent event) {
        log.info("📩 Nhận sự kiện từ Kafka: {}", event.getTitle());

        try {
            // 1. Lưu vào Database (Sử dụng dữ liệu từ DTO)
            Notification notification = Notification.builder()
                    .title(event.getTitle())
                    .message(event.getMessage())
                    .isRead(false)
                    .createdAt(LocalDateTime.now()) // Lưu thời điểm nhận thông báo
                    .build();

            Notification savedNotify = notificationRepository.save(notification);

            // 2. BẮN TIN LÊN WEBSOCKET (REAL-TIME)
            // Lưu ý: Gửi savedNotify (đã có ID) để Client có thể xử lý "đánh dấu đã đọc" sau này
            messagingTemplate.convertAndSend("/topic/notifications", savedNotify);

            log.info("🚀 Đã đẩy thông báo Real-time lên UI thành công: {}", savedNotify.getId());

        } catch (Exception e) {
            log.error("❌ Lỗi xử lý thông báo: {}", e.getMessage());
        }
    }
}