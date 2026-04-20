package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.config.MinioProperties;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.PhotoRepository;
import vn.edu.fpt.bdbp.dogservice.service.PhotoService;
import vn.edu.fpt.bdbp.dogservice.storage.MinioPhotoStorage;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
/**
 * Upload: validate kích thước + MIME ảnh; đẩy MinIO; lưu metadata {@link Photo}.
 */
public class PhotoServiceImpl implements PhotoService {

    private final PhotoRepository photoRepository;
    private final DogRepository dogRepository;
    private final MinioPhotoStorage minioPhotoStorage;
    private final MinioProperties minioProperties;
    private final long maxPhotoSizeKb;

    public PhotoServiceImpl(
            PhotoRepository photoRepository,
            DogRepository dogRepository,
            MinioPhotoStorage minioPhotoStorage,
            MinioProperties minioProperties,
            @Value("${dog.photo.max-size-kb:2048}") long maxPhotoSizeKb) {
        this.photoRepository = photoRepository;
        this.dogRepository = dogRepository;
        this.minioPhotoStorage = minioPhotoStorage;
        this.minioProperties = minioProperties;
        this.maxPhotoSizeKb = maxPhotoSizeKb;
    }

    @Override
    public void uploadDogPhoto(String dogCode, MultipartFile file) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }

        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Tệp tải lên rỗng.");
        }

        validateImageUpload(file);

        String objectKey = minioPhotoStorage.putObject(dogCode, file);

        Photo photo = new Photo();
        photo.setDogCode(dogCode);
        photo.setBucketName(minioProperties.getBucket());
        photo.setObjectKey(objectKey);
        photo.setContentType(file.getContentType());
        photo.setFileSizeBytes(file.getSize());
        photo.setOriginalFilename(file.getOriginalFilename());
        photo.setCreatedAt(LocalDateTime.now());
        photoRepository.save(photo);
    }

    /**
     * Giới hạn dung lượng theo {@code dog.photo.max-size-kb} và chỉ chấp nhận MIME {@code image/*}.
     * (Vượt {@code spring.servlet.multipart.max-file-size} thì Spring chặn trước — xử lý ở {@link vn.edu.fpt.bdbp.dogservice.exception.GlobalExceptionHandler}.)
     */
    private void validateImageUpload(MultipartFile file) {
        if (maxPhotoSizeKb <= 0) {
            throw new BadRequestException("Cấu hình dog.photo.max-size-kb không hợp lệ.");
        }
        long maxBytes = maxPhotoSizeKb * 1024L;
        long size = file.getSize();
        if (size > maxBytes) {
            double sizeKb = size / 1024.0;
            throw new BadRequestException(String.format(
                    Locale.ROOT,
                    "Ảnh không được vượt quá %d KB (file hiện ~%.1f KB).",
                    maxPhotoSizeKb,
                    sizeKb));
        }

        String contentType = file.getContentType();
        if (contentType == null || contentType.isBlank()) {
            throw new BadRequestException("Không xác định được loại file; chỉ chấp nhận ảnh (image/*).");
        }
        if (!contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new BadRequestException("Chỉ chấp nhận file ảnh (ví dụ JPEG, PNG, WebP).");
        }
    }

    @Override
    public List<Photo> getPhotosByDogCode(String dogCode) {
        return photoRepository.findByDogCode(dogCode);
    }
}
