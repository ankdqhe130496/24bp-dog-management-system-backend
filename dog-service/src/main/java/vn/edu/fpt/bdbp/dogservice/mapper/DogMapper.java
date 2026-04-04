package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;

/**
 * Map giữa Dog entity và Dog DTO (create, update, response). Dùng trong DogService.
 */
@Component
public class DogMapper {

    /** Entity → DogResponseDto (dùng cho GET, POST, PUT, PATCH response). */
    public DogResponseDto entityToResponseDto(Dog entity) {
        if (entity == null) return null;
        Couple couple = entity.getCouple();
        return new DogResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getDogCode(),
                entity.getGender(),
                entity.getBirthDate(),
                entity.getDogStatus(),
                couple != null ? couple.getId() : null,
                couple != null ? couple.getDadDogCode() : null,
                couple != null ? couple.getMomDogCode() : null,
                couple != null ? couple.getMatingDate() : null,
                couple != null ? couple.getStatus() : null,
                entity.getFeedingLevel() != null ? entity.getFeedingLevel().getNameFeedingLevel() : null,
                entity.getUnitCode(),
                entity.getUnitName(),
                entity.getBirthPlace(),
                entity.getMajorCode(),
                entity.getMajorName(),
                entity.getCaretaker(),
                entity.getDadDogName(),
                entity.getDadDogCode(),
                entity.getDadDogBirthyear(),
                entity.getDadDogAddress(),
                entity.getMomDogName(),
                entity.getMomDogCode(),
                entity.getMomDogBirthyear(),
                entity.getMomDogAddress(),
                entity.isDeath()
        );
    }

    /** DogCreateDto → Dog entity mới (dùng cho create). Couple + feedingLevel do service resolve và truyền vào. */
    public Dog createDtoToNewEntity(
            DogCreateDto dto,
            Couple couple,
            FeedingLevel feedingLevel
    ) {
        if (dto == null) return null;
        Dog entity = new Dog();
        entity.setName(dto.getName());
        entity.setBirthDate(dto.getBirthDate());
        entity.setDogCode(dto.getDogCode());
        entity.setGender(dto.getGender());
        entity.setDogStatus(dto.getDogStatus());
        entity.setCouple(couple);
        entity.setFeedingLevel(feedingLevel);
        entity.setUnitCode(dto.getUnitCode());
        entity.setUnitName(dto.getUnitName());
        entity.setBirthPlace(dto.getBirthPlace());
        entity.setMajorCode(dto.getMajorCode());
        entity.setMajorName(dto.getMajorName());
        entity.setCaretaker(dto.getCaretaker());
        entity.setDadDogName(dto.getDadDogName());
        entity.setDadDogCode(dto.getDadDogCode());
        entity.setDadDogBirthyear(dto.getDadDogBirthyear());
        entity.setDadDogAddress(dto.getDadDogAddress());
        entity.setMomDogName(dto.getMomDogName());
        entity.setMomDogCode(dto.getMomDogCode());
        entity.setMomDogBirthyear(dto.getMomDogBirthyear());
        entity.setMomDogAddress(dto.getMomDogAddress());
        return entity;
    }

    /** Ghi đè fields từ DogUpdateDto lên Dog entity có sẵn (dùng cho update). Couple do service resolve. */
    public void applyUpdateDtoToEntity(
            Dog entity,
            DogUpdateDto dto,
            Couple couple,
            FeedingLevel feedingLevel
    ) {
        if (entity == null || dto == null) return;
        entity.setName(dto.getName());
        entity.setBirthDate(dto.getBirthDate());
        entity.setGender(dto.getGender());
        entity.setDogStatus(dto.getDogStatus());
        entity.setCouple(couple);
        entity.setFeedingLevel(feedingLevel);
        entity.setUnitCode(dto.getUnitCode());
        entity.setUnitName(dto.getUnitName());
        entity.setBirthPlace(dto.getBirthPlace());
        entity.setMajorCode(dto.getMajorCode());
        entity.setMajorName(dto.getMajorName());
        entity.setCaretaker(dto.getCaretaker());
        entity.setDadDogName(dto.getDadDogName());
        entity.setDadDogCode(dto.getDadDogCode());
        entity.setDadDogBirthyear(dto.getDadDogBirthyear());
        entity.setDadDogAddress(dto.getDadDogAddress());
        entity.setMomDogName(dto.getMomDogName());
        entity.setMomDogCode(dto.getMomDogCode());
        entity.setMomDogBirthyear(dto.getMomDogBirthyear());
        entity.setMomDogAddress(dto.getMomDogAddress());
    }
}
