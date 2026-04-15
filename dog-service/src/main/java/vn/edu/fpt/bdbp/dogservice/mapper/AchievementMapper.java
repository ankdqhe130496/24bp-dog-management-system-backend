package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Achievement;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

@Component
public class AchievementMapper {
    public Achievement toEntity(AchievementCreateDto dto, Dog dog) {
        Achievement entity = new Achievement();
        entity.setDog(dog);
        entity.setTitle(dto.getTitle());
        entity.setAchievedAt(dto.getAchievedAt());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    public void applyUpdate(Achievement entity, AchievementUpdateDto dto) {
        entity.setTitle(dto.getTitle());
        entity.setAchievedAt(dto.getAchievedAt());
        entity.setDescription(dto.getDescription());
    }

    public AchievementResponseDto toDto(Achievement entity) {
        return new AchievementResponseDto(
                entity.getId(),
                entity.getDog() != null ? entity.getDog().getDogCode() : null,
                entity.getTitle(),
                entity.getAchievedAt(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getCreatedBy(),
                entity.getUpdatedAt(),
                entity.getUpdatedBy()
        );
    }
}
