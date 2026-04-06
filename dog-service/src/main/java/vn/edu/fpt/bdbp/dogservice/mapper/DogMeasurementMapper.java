package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogMeasurement;

@Component
public class DogMeasurementMapper {

    public DogMeasurement createDtoToEntity(DogMeasurementCreateDto dto, Dog dog) {
        if (dto == null || dog == null) {
            return null;
        }
        DogMeasurement entity = new DogMeasurement();
        entity.setDog(dog);
        entity.setMeasuredAt(dto.getMeasuredAt());
        entity.setWeight(dto.getWeight());
        entity.setHeight(dto.getHeight());
        entity.setNote(dto.getNote());
        return entity;
    }

    public DogMeasurementResponseDto entityToResponseDto(DogMeasurement entity) {
        if (entity == null) {
            return null;
        }
        return new DogMeasurementResponseDto(
                entity.getId(),
                entity.getDog() != null ? entity.getDog().getDogCode() : null,
                entity.getMeasuredAt(),
                entity.getWeight(),
                entity.getHeight(),
                entity.getNote(),
                entity.getCreatedAt(),
                entity.getCreatedBy(),
                entity.getUpdatedAt(),
                entity.getUpdatedBy()
        );
    }
}
