package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;

import static org.junit.jupiter.api.Assertions.*;

class DogCriteriaMapperTest {

    private final DogCriteriaMapper mapper = new DogCriteriaMapper();

    @Test
    void createDtoToEntity_nullDog_returnsNull() {
        assertNull(mapper.createDtoToEntity(new DogCriteriaCreateDto(1L, 1), null, new Criteria()));
    }

    @Test
    void entityToResponseDto_maps() {
        DogCriteria dc = new DogCriteria();
        dc.setScoreScale(3);
        Criteria c = new Criteria();
        c.setId(1L);
        c.setCriteriaName("N");
        c.setMaxScore(10);
        dc.setCriteria(c);
        Dog d = new Dog();
        d.setDogCode("D1");
        dc.setDog(d);
        assertEquals(3, mapper.entityToResponseDto(dc).getScoreScale());

        DogCriteriaUpdateScoreDto u = new DogCriteriaUpdateScoreDto();
        u.setScoreScale(7);
        mapper.applyUpdateScoreDto(dc, u);
        assertEquals(7, dc.getScoreScale());
    }
}
