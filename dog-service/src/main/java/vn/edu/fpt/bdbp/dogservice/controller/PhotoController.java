package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.service.PhotoService;

import java.util.List;

@RestController
@RequestMapping("/api/dogs/{dogCode}/photos")
@RequiredArgsConstructor
public class PhotoController {
    private final PhotoService photoService;

    @PostMapping
    public void upload(@PathVariable String dogCode, @RequestParam MultipartFile file) {
        photoService.uploadDogPhoto(dogCode, file);
    }

    @GetMapping
    public List<Photo> getPhotos(@PathVariable String dogCode) {
        return photoService.getPhotosByDogCode(dogCode);
    }
}
