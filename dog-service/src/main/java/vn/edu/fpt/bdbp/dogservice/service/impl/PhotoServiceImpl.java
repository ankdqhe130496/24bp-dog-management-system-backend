package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.PhotoRepository;
import vn.edu.fpt.bdbp.dogservice.service.PhotoService;

import java.io.IOException;
import java.util.List;

@Service
/**
 * Service xử lý nghiệp vụ upload và truy vấn ảnh chó.
 */
public class PhotoServiceImpl implements PhotoService {
    private final PhotoRepository photoRepository;
    private final DogRepository dogRepository;

    public PhotoServiceImpl(PhotoRepository photoRepository, DogRepository dogRepository) {
        this.photoRepository = photoRepository;
        this.dogRepository = dogRepository;
    }

    /**
     * Upload ảnh: kiểm tra dogCode tồn tại và file không rỗng, lưu blob vào Photo.
     **/
    @Override
    public void uploadDogPhoto(String dogCode, MultipartFile file) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }

        if (file.isEmpty()) {
            throw new BadRequestException("Tệp tải lên rỗng.");
        }

        try {
            Photo photo = new Photo();
            photo.setDogCode(dogCode);
            photo.setData(file.getBytes());
            photoRepository.save(photo);
        } catch (IOException e) {
            throw new BadRequestException("Không đọc được nội dung file.", e);
        }
    }

    /**
     * Lấy danh sách ảnh của chó theo dogCode.
     **/
    @Override
    public List<Photo> getPhotosByDogCode(String dogCode) {
        return photoRepository.findByDogCode(dogCode);
    }
}
