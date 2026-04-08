package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;

/**
 * Map giữa Dog entity và Dog DTO (create, update, response). Dùng trong DogService.
 */
@Component
public class DogMapper {

    /** Entity → DogResponseDto (dùng cho GET, POST, PUT, PATCH response). */
    public DogResponseDto entityToResponseDto(Dog entity) {
        if (entity == null) return null;
        Couple couple = entity.getCouple();
        DogStatus st = entity.getDogStatus();
        Breed breed = entity.getBreed();
        return new DogResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getDogCode(),
                entity.getGender(),
                entity.getBirthDate(),
                st != null ? st.getId() : null,
                st != null ? st.getStatusName() : null,
                couple != null ? couple.getId() : null,
                couple != null ? couple.getDadDogCode() : null,
                couple != null ? couple.getMomDogCode() : null,
                couple != null ? couple.getMatingDate() : null,
                couple != null ? couple.getStatus() : null,
                entity.getFeedingLevel() != null ? entity.getFeedingLevel().getNameFeedingLevel() : null,
                breed != null ? breed.getId() : null,
                breed != null ? breed.getBreedName() : null,
                entity.getColor(),
                entity.getCreatedAt(),
                entity.getCreatedBy(),
                entity.getUpdatedAt(),
                entity.getUpdatedBy(),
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
                entity.getParentSource(),
                entity.getBreedingReadiness() != null
                        ? entity.getBreedingReadiness()
                        : BreedingReadinessStatus.NOT_APPLICABLE,
                entity.isDeath()
        );
    }

    /** DogCreateDto → Dog entity mới. dogStatus + couple + feedingLevel + breed do service resolve. */
    public Dog createDtoToNewEntity(
            DogCreateDto dto,
            DogStatus dogStatus,
            Couple couple,
            FeedingLevel feedingLevel,
            Breed breed
    ) {
        if (dto == null) return null;
        Dog entity = new Dog();
        entity.setName(dto.getName());
        entity.setBirthDate(dto.getBirthDate());
        entity.setDogCode(dto.getDogCode());
        entity.setGender(dto.getGender());
        entity.setDogStatus(dogStatus);
        entity.setCouple(couple);
        entity.setFeedingLevel(feedingLevel);
        entity.setBreed(breed);
        entity.setColor(dto.getColor());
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
        entity.setDeath(Boolean.TRUE.equals(dto.getDeath()));
        return entity;
    }

    /** Ghi đè fields từ DogUpdateDto lên Dog entity có sẵn. */
    public void applyUpdateDtoToEntity(
            Dog entity,
            DogUpdateDto dto,
            DogStatus dogStatus,
            Couple couple,
            FeedingLevel feedingLevel,
            Breed breed
    ) {
        if (entity == null || dto == null) return;
        entity.setName(dto.getName());
        entity.setBirthDate(dto.getBirthDate());
        entity.setGender(dto.getGender());
        entity.setDogStatus(dogStatus);
        entity.setCouple(couple);
        entity.setFeedingLevel(feedingLevel);
        entity.setBreed(breed);
        entity.setColor(dto.getColor());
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
        entity.setDeath(Boolean.TRUE.equals(dto.getDeath()));
    }
}
