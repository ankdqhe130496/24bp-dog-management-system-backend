package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;

@Component
public class DogStatusMapper {

    public DogStatusResponseDto entityToResponseDto(DogStatus entity) {
        if (entity == null) {
            return null;
        }
        return new DogStatusResponseDto(entity.getId(), entity.getStatusName());
    }

    public DogStatus createDtoToEntity(DogStatusCreateDto dto) {
        if (dto == null) {
            return null;
        }
        DogStatus entity = new DogStatus();
        entity.setStatusName(dto.getStatusName());
        return entity;
    }

    public void applyUpdateDtoToEntity(DogStatus entity, DogStatusUpdateDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setStatusName(dto.getStatusName());
    }
}
