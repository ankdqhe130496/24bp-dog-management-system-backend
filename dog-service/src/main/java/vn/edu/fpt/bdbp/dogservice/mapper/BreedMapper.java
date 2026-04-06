package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;

@Component
public class BreedMapper {

    public BreedResponseDto entityToResponseDto(Breed entity) {
        if (entity == null) {
            return null;
        }
        return new BreedResponseDto(
                entity.getId(),
                entity.getBreedName(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getCreatedBy(),
                entity.getUpdatedAt(),
                entity.getUpdatedBy()
        );
    }

    public Breed createDtoToEntity(BreedCreateDto dto) {
        if (dto == null) {
            return null;
        }
        Breed entity = new Breed();
        entity.setBreedName(dto.getBreedName());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    public void applyUpdateDtoToEntity(Breed entity, BreedUpdateDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setBreedName(dto.getBreedName());
        entity.setDescription(dto.getDescription());
    }
}
