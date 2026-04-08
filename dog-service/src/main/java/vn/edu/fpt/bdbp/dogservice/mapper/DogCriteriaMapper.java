package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;

@Component
public class DogCriteriaMapper {

    public DogCriteria createDtoToEntity(DogCriteriaCreateDto dto, Dog dog, Criteria criteria) {
        if (dto == null || dog == null || criteria == null) {
            return null;
        }
        DogCriteria entity = new DogCriteria();
        entity.setDog(dog);
        entity.setCriteria(criteria);
        entity.setScoreScale(dto.getScoreScale());
        return entity;
    }

    public void applyUpdateScoreDto(DogCriteria entity, DogCriteriaUpdateScoreDto dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setScoreScale(dto.getScoreScale());
    }

    public DogCriteriaResponseDto entityToResponseDto(DogCriteria dc) {
        if (dc == null) {
            return null;
        }
        return new DogCriteriaResponseDto(
                dc.getId(),
                dc.getCriteria() != null ? dc.getCriteria().getId() : null,
                dc.getCriteria() != null ? dc.getCriteria().getCriteriaName() : null,
                dc.getCriteria() != null ? dc.getCriteria().getMaxScore() : null,
                dc.getScoreScale(),
                dc.getDog() != null ? dc.getDog().getDogCode() : null
        );
    }
}
