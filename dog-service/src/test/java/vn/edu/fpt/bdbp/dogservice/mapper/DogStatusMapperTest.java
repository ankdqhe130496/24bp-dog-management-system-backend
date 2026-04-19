package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;

import static org.junit.jupiter.api.Assertions.*;

class DogStatusMapperTest {

    private final DogStatusMapper mapper = new DogStatusMapper();

    @Test
    void entityToResponseDto_maps() {
        DogStatus s = new DogStatus();
        s.setId(1L);
        s.setStatusName("S");
        assertEquals("S", mapper.entityToResponseDto(s).getStatusName());
    }

    @Test
    void createAndApplyUpdate() {
        DogStatusCreateDto c = new DogStatusCreateDto();
        c.setStatusName("A");
        DogStatus e = mapper.createDtoToEntity(c);
        DogStatusUpdateDto u = new DogStatusUpdateDto();
        u.setStatusName("B");
        mapper.applyUpdateDtoToEntity(e, u);
        assertEquals("B", e.getStatusName());
    }
}
