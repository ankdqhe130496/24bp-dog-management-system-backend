package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;

import static org.junit.jupiter.api.Assertions.*;

class BreedMapperTest {

    private final BreedMapper mapper = new BreedMapper();

    @Test
    void entityToResponseDto_null_returnsNull() {
        assertNull(mapper.entityToResponseDto(null));
    }

    @Test
    void createDtoToEntity_null_returnsNull() {
        assertNull(mapper.createDtoToEntity(null));
    }

    @Test
    void roundTrip_createAndUpdate() {
        BreedCreateDto c = new BreedCreateDto();
        c.setBreedName("Lab");
        c.setDescription("d");
        Breed e = mapper.createDtoToEntity(c);
        assertEquals("Lab", e.getBreedName());

        BreedUpdateDto u = new BreedUpdateDto();
        u.setBreedName("X");
        u.setDescription("y");
        mapper.applyUpdateDtoToEntity(e, u);
        assertEquals("X", e.getBreedName());
    }
}
