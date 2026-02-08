package vn.edu.fpt.bdbp.dogservice.service;

import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;

import java.util.List;

public interface PhotoService {
    void uploadDogPhoto(String dogCode, MultipartFile file);
    List<Photo> getPhotosByDogCode(String dogCode);
}
