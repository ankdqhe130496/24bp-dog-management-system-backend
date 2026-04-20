package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogMeasurement;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMeasurementMapper;
import vn.edu.fpt.bdbp.dogservice.repository.DogMeasurementRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DogMeasurementServiceImplTest {

    @Mock
    private DogMeasurementRepository dogMeasurementRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private DogMeasurementMapper dogMeasurementMapper;

    @InjectMocks
    private DogMeasurementServiceImpl measurementService;

    @Test
    void addMeasurement_dogNotFound_throws() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);

        DogMeasurementCreateDto dto = validDto();
        assertThrows(BadRequestException.class, () -> measurementService.addMeasurement("X", dto));
    }

    @Test
    void addMeasurement_nullWeight_throws() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);

        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setHeight(new BigDecimal("40.00"));

        assertThrows(BadRequestException.class, () -> measurementService.addMeasurement("D1", dto));
    }

    @Test
    void addMeasurement_nullHeight_throws() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setWeight(new BigDecimal("10.00"));
        assertThrows(BadRequestException.class, () -> measurementService.addMeasurement("D1", dto));
    }

    @Test
    void addMeasurement_nonPositive_throws() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setWeight(new BigDecimal("0.00"));
        dto.setHeight(new BigDecimal("40.00"));
        assertThrows(BadRequestException.class, () -> measurementService.addMeasurement("D1", dto));
    }

    @Test
    void addMeasurement_tooManyDecimals_throws() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setWeight(new BigDecimal("10.123"));
        dto.setHeight(new BigDecimal("40.00"));
        assertThrows(BadRequestException.class, () -> measurementService.addMeasurement("D1", dto));
    }

    @Test
    void addMeasurement_valueTooLarge_throws() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);

        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setWeight(new BigDecimal("1000.00"));
        dto.setHeight(new BigDecimal("40.00"));

        assertThrows(BadRequestException.class, () -> measurementService.addMeasurement("D1", dto));
    }

    @Test
    void addMeasurement_success_saves() {
        Dog dog = new Dog();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);

        DogMeasurementCreateDto dto = validDto();
        DogMeasurement entity = new DogMeasurement();
        DogMeasurement saved = new DogMeasurement();
        when(dogMeasurementMapper.createDtoToEntity(dto, dog)).thenReturn(entity);
        when(dogMeasurementRepository.save(entity)).thenReturn(saved);
        when(dogMeasurementMapper.entityToResponseDto(saved)).thenReturn(new DogMeasurementResponseDto());

        DogMeasurementResponseDto out = measurementService.addMeasurement("D1", dto);

        assertNotNull(out);
        verify(dogMeasurementRepository).save(entity);
    }

    @Test
    void getMeasurementsByDogCode_returnsMapped() {
        DogMeasurement m = new DogMeasurement();
        when(dogMeasurementRepository.findByDog_DogCodeOrderByMeasuredAtDesc("D1")).thenReturn(List.of(m));
        when(dogMeasurementMapper.entityToResponseDto(m)).thenReturn(new DogMeasurementResponseDto());

        List<DogMeasurementResponseDto> list = measurementService.getMeasurementsByDogCode("D1");

        assertEquals(1, list.size());
    }

    @Test
    void getMeasurementsByDogCode_empty() {
        when(dogMeasurementRepository.findByDog_DogCodeOrderByMeasuredAtDesc("D1")).thenReturn(Collections.emptyList());

        assertTrue(measurementService.getMeasurementsByDogCode("D1").isEmpty());
    }

    private static DogMeasurementCreateDto validDto() {
        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setWeight(new BigDecimal("12.50"));
        dto.setHeight(new BigDecimal("45.00"));
        return dto;
    }
}
