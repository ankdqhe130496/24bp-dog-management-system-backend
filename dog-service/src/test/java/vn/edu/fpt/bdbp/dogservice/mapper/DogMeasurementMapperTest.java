package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogMeasurement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DogMeasurementMapperTest {

    private final DogMeasurementMapper mapper = new DogMeasurementMapper();

    @Test
    void createDtoToEntity_null_returnsNull() {
        assertNull(mapper.createDtoToEntity(new DogMeasurementCreateDto(), null));
    }

    @Test
    void entityToResponseDto_roundTrip() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        DogMeasurementCreateDto dto = new DogMeasurementCreateDto();
        dto.setWeight(BigDecimal.TEN);
        dto.setHeight(BigDecimal.ONE);
        DogMeasurement e = mapper.createDtoToEntity(dto, dog);
        e.setMeasuredAt(LocalDateTime.now());
        assertNotNull(mapper.entityToResponseDto(e));
    }
}
