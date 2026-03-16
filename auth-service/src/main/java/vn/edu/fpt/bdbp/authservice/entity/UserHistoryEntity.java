package vn.edu.fpt.bdbp.authservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 15/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 15/03/2026
 *
 *
 */
@Entity
@Table(name = "24bp_dms_user_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * username thực hiện hành động
     */
    @Column(nullable = false, length = 100)
    private String username;

    /**
     * hành động: LOGIN, CREATE_USER, UPDATE_USER
     */
    @Column(nullable = false, length = 100)
    private String action;

    /**
     * mô tả ngắn
     */
    @Column(length = 255)
    private String description;

    /**
     * trạng thái thành công hay thất bại
     */
    private Boolean status;

    /**
     * message chi tiết
     */
    @Column(length = 255)
    private String message;

    /**
     * thời gian
     */
    @Column(nullable = false)
    private LocalDateTime createdAt;
}