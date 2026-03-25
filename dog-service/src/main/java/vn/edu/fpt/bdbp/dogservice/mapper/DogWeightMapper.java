package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogWeight;

@Component
public class DogWeightMapper {

    public DogWeight createDtoToEntity(DogWeightCreateDto dto, Dog dog) {
        if (dto == null || dog == null) {
            return null;
        }
        DogWeight entity = new DogWeight();
        entity.setDog(dog);
        entity.setWeightDate(dto.getWeightDate());
        entity.setWeight(dto.getWeight());
        return entity;
    }

    public DogWeightResponseDto entityToResponseDto(DogWeight entity) {
        if (entity == null) {
            return null;
        }
        return new DogWeightResponseDto(
                entity.getDog() != null ? entity.getDog().getDogCode() : null,
                entity.getWeightDate(),
                entity.getWeight()
        );
    }
}
