package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;

/**
 * Map giữa Criteria entity và Criteria DTO (response). Dùng trong CriteriaService.
 */
@Component
public class CriteriaMapper {

    /** Entity → CriteriaResponseDto. */
    public CriteriaResponseDto entityToResponseDto(Criteria entity) {
        if (entity == null) {
            return null;
        }
        return new CriteriaResponseDto(
                entity.getId(),
                entity.getCriteriaName(),
                entity.getDescription(),
                entity.getMaxScore()
        );
    }

    public Criteria createDtoToEntity(CriteriaCreateDto dto) {
        if (dto == null) {
            return null;
        }
        Criteria entity = new Criteria();
        entity.setCriteriaName(dto.getCriteriaName());
        entity.setDescription(dto.getDescription());
        entity.setMaxScore(dto.getMaxScore());
        return entity;
    }

    public void applyUpdateDtoToEntity(Criteria entity, CriteriaUpdateDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setCriteriaName(dto.getCriteriaName());
        entity.setDescription(dto.getDescription());
        entity.setMaxScore(dto.getMaxScore());
    }
}

