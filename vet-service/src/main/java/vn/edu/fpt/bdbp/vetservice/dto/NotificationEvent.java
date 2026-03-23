package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationEvent {
    private String title;
    private String message;
    private String type;
    private LocalDateTime createdAt;
}