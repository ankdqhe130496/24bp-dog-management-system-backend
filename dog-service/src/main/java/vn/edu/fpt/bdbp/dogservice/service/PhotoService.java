package vn.edu.fpt.bdbp.dogservice.service;

import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;

import java.util.List;

public interface PhotoService {

    /**
     * Upload một ảnh cho chó (dogCode phải tồn tại).
     **/
    void uploadDogPhoto(String dogCode, MultipartFile file);

    /**
     * Lấy danh sách ảnh của chó theo dogCode.
     **/
    List<Photo> getPhotosByDogCode(String dogCode);
}
