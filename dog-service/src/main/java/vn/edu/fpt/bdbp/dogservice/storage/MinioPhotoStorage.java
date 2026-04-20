package vn.edu.fpt.bdbp.dogservice.storage;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.config.MinioProperties;

import java.io.InputStream;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Upload object lên MinIO; tạo bucket nếu chưa có (một lần mỗi process).
 */
@Component
@RequiredArgsConstructor
public class MinioPhotoStorage {

    private final MinioClient minioClient;
    private final MinioProperties minioProperties;
    private final AtomicBoolean bucketEnsured = new AtomicBoolean(false);

    public void ensureBucketExists() {
        if (bucketEnsured.get()) {
            return;
        }
        synchronized (this) {
            if (bucketEnsured.get()) {
                return;
            }
            String bucket = minioProperties.getBucket();
            try {
                boolean exists = minioClient.bucketExists(
                        BucketExistsArgs.builder().bucket(bucket).build());
                if (!exists) {
                    minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
                }
                bucketEnsured.set(true);
            } catch (Exception e) {
                throw new BadRequestException("Không tạo/kiểm tra được bucket MinIO '" + bucket + "': " + e.getMessage());
            }
        }
    }

    /**
     * Đẩy file lên MinIO; trả về object key đã lưu.
     */
    public String putObject(String dogCode, MultipartFile file) {
        ensureBucketExists();
        String objectKey = buildObjectKey(dogCode, file.getOriginalFilename());
        String bucket = minioProperties.getBucket();
        String contentType = file.getContentType();
        long size = file.getSize();
        try (InputStream in = file.getInputStream()) {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucket)
                            .object(objectKey)
                            .stream(in, size, -1)
                            .contentType(contentType != null ? contentType : "application/octet-stream")
                            .build());
        } catch (Exception e) {
            throw new BadRequestException("Không upload được ảnh lên MinIO: " + e.getMessage());
        }
        return objectKey;
    }

    private static String buildObjectKey(String dogCode, String originalFilename) {
        String safe = safeFilename(originalFilename);
        return "dogs/" + dogCode + "/" + UUID.randomUUID() + "_" + safe;
    }

    private static String safeFilename(String name) {
        if (name == null || name.isBlank()) {
            return "image";
        }
        String base = name.replace('\\', '/');
        int slash = base.lastIndexOf('/');
        if (slash >= 0) {
            base = base.substring(slash + 1);
        }
        base = base.replaceAll("[^a-zA-Z0-9._-]", "_");
        if (base.length() > 200) {
            base = base.substring(0, 200);
        }
        return base.isEmpty() ? "image" : base;
    }
}
