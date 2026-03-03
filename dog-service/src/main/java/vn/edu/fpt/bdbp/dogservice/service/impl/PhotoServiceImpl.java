package vn.edu.fpt.bdbp.dogservice.service.impl;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.PhotoRepository;
import vn.edu.fpt.bdbp.dogservice.service.PhotoService;

import java.io.IOException;
import java.util.List;

/** Implementation của PhotoService: upload ảnh theo dogCode, lấy list ảnh theo dogCode. */
@Service
public class PhotoServiceImpl implements PhotoService {
    private final PhotoRepository photoRepository;
    private final DogRepository dogRepository;

    public PhotoServiceImpl(PhotoRepository photoRepository, DogRepository dogRepository) {
        this.photoRepository = photoRepository;
        this.dogRepository = dogRepository;
    }

    /** Upload ảnh: kiểm tra dogCode tồn tại và file không rỗng, lưu blob vào Photo. */
    @Override
    public void uploadDogPhoto(String dogCode, MultipartFile file) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }

        if (file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        try {
            Photo photo = new Photo();
            photo.setDogCode(dogCode);
            photo.setData(file.getBytes());
            photoRepository.save(photo);
        } catch (IOException e) {
            throw new RuntimeException("Cannot read file", e);
        }
    }

    /** Lấy danh sách ảnh của chó theo dogCode. */
    @Override
    public List<Photo> getPhotosByDogCode(String dogCode) {
        return photoRepository.findByDogCode(dogCode);
    }
}
