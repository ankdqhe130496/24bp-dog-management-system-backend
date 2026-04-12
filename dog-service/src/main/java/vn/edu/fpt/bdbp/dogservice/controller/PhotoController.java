package vn.edu.fpt.bdbp.dogservice.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.service.PhotoService;
import vn.edu.fpt.bdbp.dogservice.util.PaginationUtil;

import java.util.List;

/**
 * API ảnh chó: upload và lấy danh sách ảnh theo dogCode.
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX + "/dogs/{dogCode}/photos")
public class PhotoController {
    private final PhotoService photoService;

    public PhotoController(PhotoService photoService) {
        this.photoService = photoService;
    }

    /** Upload một ảnh cho chó (path: dogCode, form: file). */
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> upload(
            @PathVariable String dogCode,
            @RequestParam MultipartFile file
    ) {
        photoService.uploadDogPhoto(dogCode, file);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(null));
    }

    /** Lấy danh sách ảnh của chó theo dogCode. */
    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponseDto<Photo>>> getPhotos(
            @PathVariable String dogCode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(PaginationUtil.paginate(photoService.getPhotosByDogCode(dogCode), page, size))
        );
    }
}
