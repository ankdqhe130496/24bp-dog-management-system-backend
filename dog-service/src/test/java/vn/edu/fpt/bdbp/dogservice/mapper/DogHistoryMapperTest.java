package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class DogHistoryMapperTest {

    private final DogHistoryMapper mapper = new DogHistoryMapper();

    @Test
    void entityToResponseDto_null_returnsNull() {
        assertNull(mapper.entityToResponseDto(null));
    }

    @Test
    void createHistoryEntity_populates() {
        Dog dog = new Dog();
        dog.setName("N");
        DogStatus st = new DogStatus();
        st.setId(1L);
        st.setStatusName("S");
        LocalDateTime t = LocalDateTime.now();
        DogHistory h = mapper.createHistoryEntity(
                dog, st, DogHistoryType.DOG_UPDATE, "d", "c", t, "u");
        assertEquals(DogHistoryType.DOG_UPDATE, h.getHistoryType());
        assertEquals("u", h.getCreatedBy());
    }
}
