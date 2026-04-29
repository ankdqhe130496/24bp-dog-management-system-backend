package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.mock.web.MockMultipartFile;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.config.MinioProperties;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.Photo;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.PhotoRepository;
import vn.edu.fpt.bdbp.dogservice.storage.MinioPhotoStorage;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class PhotoServiceImplTest {

    @Mock
    private PhotoRepository photoRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private MinioPhotoStorage minioPhotoStorage;
    @Mock
    private MinioProperties minioProperties;

    private PhotoServiceImpl photoService;

    @BeforeEach
    void setUp() {
        photoService = new PhotoServiceImpl(photoRepository, dogRepository, minioPhotoStorage, minioProperties, 2048L);
    }

    @Test
    void uploadDogPhoto_dogNotFound_throws() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);
        assertThrows(BadRequestException.class,
                () -> photoService.uploadDogPhoto("X", new MockMultipartFile("f", "a.png", "image/png", new byte[]{1})));
    }

    @Test
    void uploadDogPhoto_nullFile_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(new Dog());
        assertThrows(BadRequestException.class, () -> photoService.uploadDogPhoto("D1", null));
    }

    @Test
    void uploadDogPhoto_emptyFile_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(new Dog());
        assertThrows(BadRequestException.class,
                () -> photoService.uploadDogPhoto("D1", new MockMultipartFile("f", "a.png", "image/png", new byte[]{})));
    }

    @Test
    void uploadDogPhoto_invalidMaxSizeConfig_throws() {
        PhotoServiceImpl badCfg = new PhotoServiceImpl(
                photoRepository, dogRepository, minioPhotoStorage, minioProperties, 0L);
        when(dogRepository.findByDogCode("D1")).thenReturn(new Dog());
        MockMultipartFile file = new MockMultipartFile("f", "a.png", "image/png", new byte[]{1});
        assertThrows(BadRequestException.class, () -> badCfg.uploadDogPhoto("D1", file));
    }

    @Test
    void uploadDogPhoto_blankContentType_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(new Dog());
        MockMultipartFile file = new MockMultipartFile("f", "a.png", " ", new byte[]{1});
        assertThrows(BadRequestException.class, () -> photoService.uploadDogPhoto("D1", file));
    }

    @Test
    void uploadDogPhoto_notImage_throws() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        MockMultipartFile file = new MockMultipartFile("f", "a.pdf", "application/pdf", new byte[]{1});
        assertThrows(BadRequestException.class, () -> photoService.uploadDogPhoto("D1", file));
    }

    @Test
    void uploadDogPhoto_tooLarge_throws() {
        PhotoServiceImpl smallLimit = new PhotoServiceImpl(
                photoRepository, dogRepository, minioPhotoStorage, minioProperties, 1L);
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        byte[] big = new byte[10_000];
        MockMultipartFile file = new MockMultipartFile("f", "a.png", "image/png", big);
        assertThrows(BadRequestException.class, () -> smallLimit.uploadDogPhoto("D1", file));
    }

    @Test
    void uploadDogPhoto_success_savesMetadata() {
        when(minioProperties.getBucket()).thenReturn("b");
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(minioPhotoStorage.putObject(eq("D1"), any())).thenReturn("dogs/D1/k.png");
        MockMultipartFile file = new MockMultipartFile("f", "a.png", "image/png", new byte[]{1, 2});

        photoService.uploadDogPhoto("D1", file);

        verify(photoRepository).save(any(Photo.class));
    }

    @Test
    void getPhotosByDogCode_delegates() {
        when(photoRepository.findByDogCode("D1")).thenReturn(Collections.emptyList());
        List<Photo> list = photoService.getPhotosByDogCode("D1");
        assertTrue(list.isEmpty());
    }
}
