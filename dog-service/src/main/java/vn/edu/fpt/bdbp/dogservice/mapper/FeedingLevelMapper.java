package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;

@Component
public class FeedingLevelMapper {

    public FeedingLevelResponseDto entityToResponseDto(FeedingLevel entity) {
        if (entity == null) {
            return null;
        }
        return new FeedingLevelResponseDto(
                entity.getId(),
                entity.getNameFeedingLevel(),
                entity.getCost()
        );
    }

    public FeedingLevel createDtoToEntity(FeedingLevelCreateDto dto) {
        if (dto == null) {
            return null;
        }
        FeedingLevel entity = new FeedingLevel();
        entity.setNameFeedingLevel(dto.getNameFeedingLevel());
        entity.setCost(dto.getCost());
        return entity;
    }

    public void applyUpdateDtoToEntity(FeedingLevel entity, FeedingLevelUpdateDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setNameFeedingLevel(dto.getNameFeedingLevel());
        entity.setCost(dto.getCost());
    }
}
