package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.time.LocalDateTime;

@Component
public class DogHistoryMapper {

    public DogHistoryResponseDto entityToResponseDto(DogHistory entity) {
        if (entity == null) {
            return null;
        }
        DogStatus st = entity.getDogStatus();
        DogHistoryResponseDto dto = new DogHistoryResponseDto();
        dto.setId(entity.getId());
        dto.setDogCode(entity.getDog() != null ? entity.getDog().getDogCode() : null);
        dto.setDogStatusId(st != null ? st.getId() : null);
        dto.setDogStatusName(st != null ? st.getStatusName() : null);
        dto.setHistoryType(entity.getHistoryType());
        dto.setDescription(entity.getDescription());
        dto.setChangeSummary(entity.getChangeSummary());
        dto.setName(entity.getName());
        dto.setBirthDate(entity.getBirthDate());
        dto.setGender(entity.getGender());
        dto.setBreedId(entity.getBreedId());
        dto.setBreedName(entity.getBreedName());
        dto.setCoupleId(entity.getCoupleId());
        dto.setCoupleDadDogCode(entity.getCoupleDadDogCode());
        dto.setCoupleMomDogCode(entity.getCoupleMomDogCode());
        dto.setColor(entity.getColor());
        dto.setUnitCode(entity.getUnitCode());
        dto.setUnitName(entity.getUnitName());
        dto.setBirthPlace(entity.getBirthPlace());
        dto.setMajorCode(entity.getMajorCode());
        dto.setMajorName(entity.getMajorName());
        dto.setCaretaker(entity.getCaretaker());
        dto.setBreedingReadiness(entity.getBreedingReadiness());
        dto.setDeath(entity.getDeath());
        dto.setCriteriaSnapshot(entity.getCriteriaSnapshot());
        dto.setEventTime(entity.getEventTime());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setApproveBy(entity.getApproveBy());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setApproveDate(entity.getApproveDate());
        return dto;
    }

    public DogHistory createHistoryEntity(
            Dog dog,
            DogStatus status,
            DogHistoryType historyType,
            String description,
            String changeSummary,
            LocalDateTime eventTime,
            String createdBy) {
        DogHistory history = new DogHistory();
        history.setDog(dog);
        history.setDogStatus(status);
        history.setHistoryType(historyType);
        history.setDescription(description);
        history.setChangeSummary(changeSummary);
        history.setEventTime(eventTime != null ? eventTime : DateUtil.now());
        if (dog != null) {
            history.setName(dog.getName());
            history.setBirthDate(dog.getBirthDate());
            history.setGender(dog.getGender() != null ? dog.getGender().name() : null);
            history.setBreedId(dog.getBreed() != null ? dog.getBreed().getId() : null);
            history.setBreedName(dog.getBreed() != null ? dog.getBreed().getBreedName() : null);
            history.setCoupleId(dog.getCouple() != null ? dog.getCouple().getId() : null);
            history.setCoupleDadDogCode(dog.getCouple() != null ? dog.getCouple().getDadDogCode() : null);
            history.setCoupleMomDogCode(dog.getCouple() != null ? dog.getCouple().getMomDogCode() : null);
            history.setColor(dog.getColor());
            history.setUnitCode(dog.getUnitCode());
            history.setUnitName(dog.getUnitName());
            history.setBirthPlace(dog.getBirthPlace());
            history.setMajorCode(dog.getMajorCode());
            history.setMajorName(dog.getMajorName());
            history.setCaretaker(dog.getCaretaker());
            history.setBreedingReadiness(dog.getBreedingReadiness() != null ? dog.getBreedingReadiness().name() : null);
            history.setDeath(dog.isDeath());
        }
        history.setCreatedBy(createdBy);
        history.setCreatedDate(DateUtil.now());
        history.setApproveBy(null);
        history.setApproveDate(null);
        return history;
    }
}
