package vn.edu.fpt.bdbp.notificationservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @Column(length = 500)
    private String message;


    @Column(name = "is_read")
    private Boolean isRead;


    @Column(name = "created_at")
    private LocalDateTime createdAt;
}