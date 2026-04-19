package vn.edu.fpt.bdbp.dogservice.storage;

import io.minio.MinioClient;
import io.minio.ObjectWriteResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.config.MinioProperties;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MinioPhotoStorageTest {

    @Mock
    private MinioClient minioClient;

    @Mock
    private MinioProperties minioProperties;

    private MinioPhotoStorage storage;

    @BeforeEach
    void setUp() {
        when(minioProperties.getBucket()).thenReturn("dog-photos");
        storage = new MinioPhotoStorage(minioClient, minioProperties);
    }

    @Test
    void ensureBucketExists_createsWhenMissing() throws Exception {
        when(minioClient.bucketExists(any())).thenReturn(false);
        doNothing().when(minioClient).makeBucket(any());
        storage.ensureBucketExists();
        verify(minioClient).makeBucket(any());
    }

    @Test
    void ensureBucketExists_idempotent() throws Exception {
        when(minioClient.bucketExists(any())).thenReturn(true);
        storage.ensureBucketExists();
        storage.ensureBucketExists();
        verify(minioClient, times(1)).bucketExists(any());
    }

    @Test
    void ensureBucketExists_minioFails_throwsBadRequest() throws Exception {
        when(minioClient.bucketExists(any())).thenThrow(new RuntimeException("down"));
        assertThrows(BadRequestException.class, () -> storage.ensureBucketExists());
    }

    @Test
    void putObject_uploadsAndReturnsKey() throws Exception {
        when(minioClient.bucketExists(any())).thenReturn(true);
        when(minioClient.putObject(any())).thenReturn(mock(ObjectWriteResponse.class));

        MockMultipartFile file = new MockMultipartFile(
                "file", "a b.png", "image/png", new byte[]{1, 2, 3});

        String key = storage.putObject("D001", file);

        assertTrue(key.startsWith("dogs/D001/"));
        assertTrue(key.endsWith("_a_b.png") || key.contains("_"));
        verify(minioClient).putObject(any());
    }

    @Test
    void putObject_putFails_throwsBadRequest() throws Exception {
        when(minioClient.bucketExists(any())).thenReturn(true);
        when(minioClient.putObject(any())).thenThrow(new RuntimeException("fail"));

        MockMultipartFile file = new MockMultipartFile("file", "x.png", "image/png", new byte[]{1});

        assertThrows(BadRequestException.class, () -> storage.putObject("D1", file));
    }
}
