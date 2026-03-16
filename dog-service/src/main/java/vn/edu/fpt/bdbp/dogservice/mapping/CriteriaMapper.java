package vn.edu.fpt.bdbp.dogservice.mapping;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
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
                entity.getScoreScale()
        );
    }
}

