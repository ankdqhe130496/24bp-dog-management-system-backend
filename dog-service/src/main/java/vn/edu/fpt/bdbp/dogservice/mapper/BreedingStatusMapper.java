package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatus;

@Component
public class BreedingStatusMapper {

    public BreedingStatusResponseDto entityToResponseDto(BreedingStatus entity) {
        if (entity == null) {
            return null;
        }
        return new BreedingStatusResponseDto(
                entity.getId(),
                entity.getCode(),
                entity.getName()
        );
    }

    public BreedingStatus createDtoToEntity(BreedingStatusCreateDto dto) {
        if (dto == null) {
            return null;
        }
        BreedingStatus entity = new BreedingStatus();
        entity.setCode(dto.getCode());
        entity.setName(dto.getName());
        return entity;
    }

    public void applyUpdateDtoToEntity(BreedingStatus entity, BreedingStatusUpdateDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setCode(dto.getCode());
        entity.setName(dto.getName());
    }
}

