package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Metadata ảnh chó trỏ tới object trên MinIO (S3-compatible), không lưu nội dung file trong DB.
 * Khi tích hợp MinIO: upload bytes lên bucket, sau đó lưu bản ghi với {@code bucketName} + {@code objectKey}.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_photo", indexes = @Index(name = "idx_photo_dog_code", columnList = "dog_code"))
public class Photo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "dog_code", nullable = false)
    private String dogCode;

    /** Tên bucket MinIO (có thể trùng cấu hình mặc định toàn hệ thống). */
    @Column(name = "bucket_name", length = 255)
    private String bucketName;

    /**
     * Key object trong bucket (ví dụ {@code dogs/D001/uuid-anh.jpg}).
     * Đây là định danh dùng với MinIO SDK {@code putObject}/{@code getObject}.
     */
    @Column(name = "object_key", length = 1024)
    private String objectKey;

    @Column(name = "content_type", length = 255)
    private String contentType;

    @Column(name = "file_size_bytes")
    private Long fileSizeBytes;

    @Column(name = "original_filename", length = 512)
    private String originalFilename;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
