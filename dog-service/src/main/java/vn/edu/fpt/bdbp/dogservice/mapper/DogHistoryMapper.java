package vn.edu.fpt.bdbp.dogservice.mapper;

import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;

@Component
public class DogHistoryMapper {

    public DogHistoryResponseDto entityToResponseDto(DogHistory entity) {
        if (entity == null) {
            return null;
        }
        DogStatus st = entity.getDogStatus();
        return new DogHistoryResponseDto(
                entity.getId(),
                entity.getDog() != null ? entity.getDog().getDogCode() : null,
                st != null ? st.getId() : null,
                st != null ? st.getStatusName() : null,
                entity.getNote(),
                entity.getCreatedBy(),
                entity.getApproveBy(),
                entity.getCreatedDate(),
                entity.getApproveDate()
        );
    }

    public DogHistory createHistoryEntity(Dog dog, DogStatus status, String note, String createdBy) {
        DogHistory history = new DogHistory();
        history.setDog(dog);
        history.setDogStatus(status);
        history.setNote(note);
        history.setCreatedBy(createdBy);
        history.setCreatedDate(DateUtil.now());
        history.setApproveBy(null);
        history.setApproveDate(null);
        return history;
    }
}
