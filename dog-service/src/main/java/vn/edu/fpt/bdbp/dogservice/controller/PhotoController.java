package vn.edu.fpt.bdbp.dogservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.service.PhotoService;

import java.util.List;

@RestController
@RequestMapping("/api/dogs/{dogCode}/photos")
public class PhotoController {
    private final PhotoService photoService;

    public PhotoController(PhotoService photoService){
        this.photoService = photoService;
    }

    @PostMapping
    public ResponseEntity<Void> upload(@PathVariable String dogCode, @RequestParam MultipartFile file) {
        photoService.uploadDogPhoto(dogCode, file);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<Photo>> getPhotos(@PathVariable String dogCode) {
        return ResponseEntity.ok(photoService.getPhotosByDogCode(dogCode));
    }
}
