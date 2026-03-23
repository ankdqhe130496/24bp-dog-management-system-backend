package vn.edu.fpt.bdbp.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationEvent {
    private String title;
    private String message;
    private String type; // Ví dụ: APPOINTMENT_UPDATE
    private LocalDateTime createdAt;
}
