package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.dto.NotificationEvent;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationKafkaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    // Hàm này sẽ giải quyết lỗi "Cannot resolve method sendNotification"
    public void sendNotification(String title, String message, String type) {
        NotificationEvent event = NotificationEvent.builder()
                .title(title)
                .message(message)
                .type(type)
                .createdAt(LocalDateTime.now())
                .build();

        log.info("🚀 Đang gửi thông báo sang Kafka: {}", title);

        // Tên topic phải khớp với bên Notification-Service đang nghe
        kafkaTemplate.send("vet-notifications", event);
    }
}