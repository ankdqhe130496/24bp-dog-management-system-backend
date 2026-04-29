package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.time.LocalDate;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class CoupleMapperTest {

    private final CoupleMapper mapper = new CoupleMapper();

    @Test
    void entityToResponseDto_null_returnsNull() {
        assertNull(mapper.entityToResponseDto(null));
    }

    @Test
    void createDtoToNewEntity_maps() {
        CoupleCreateDto dto = new CoupleCreateDto();
        dto.setDadDogCode("A");
        dto.setMomDogCode("B");
        dto.setMatingDate(LocalDate.now());
        dto.setStatus(CoupleStatus.MONITORING);
        Couple c = mapper.createDtoToNewEntity(dto);
        assertEquals("A", c.getDadDogCode());
    }

    @Test
    void entityAndDogsToResponseDto() {
        Couple c = new Couple();
        c.setId(1L);
        assertNotNull(mapper.entityAndDogsToResponseDto(c, Collections.emptyList()));
    }
}
