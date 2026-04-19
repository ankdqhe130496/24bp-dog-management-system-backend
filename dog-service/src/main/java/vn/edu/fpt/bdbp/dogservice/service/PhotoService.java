package vn.edu.fpt.bdbp.dogservice.service;

import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;

import java.util.List;

public interface PhotoService {

    /**
     * Upload một ảnh cho chó (sau này: MinIO + lưu metadata {@link vn.edu.fpt.bdbp.dogservice.entity.Photo}).
     **/
    void uploadDogPhoto(String dogCode, MultipartFile file);

    /**
     * Lấy danh sách metadata ảnh của chó theo dogCode.
     **/
    List<Photo> getPhotosByDogCode(String dogCode);
}
