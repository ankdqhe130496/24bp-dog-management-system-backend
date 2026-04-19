package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;

import static org.junit.jupiter.api.Assertions.*;

class CriteriaMapperTest {

    private final CriteriaMapper mapper = new CriteriaMapper();

    @Test
    void entityToResponseDto_null_returnsNull() {
        assertNull(mapper.entityToResponseDto(null));
    }

    @Test
    void createAndUpdate() {
        CriteriaCreateDto c = new CriteriaCreateDto();
        c.setCriteriaName("C");
        c.setMaxScore(10);
        Criteria e = mapper.createDtoToEntity(c);
        assertEquals(10, e.getMaxScore());

        CriteriaUpdateDto u = new CriteriaUpdateDto();
        u.setCriteriaName("N");
        u.setMaxScore(5);
        mapper.applyUpdateDtoToEntity(e, u);
        assertEquals("N", e.getCriteriaName());
    }
}
