package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

import static org.junit.jupiter.api.Assertions.*;

class DogMapperTest {

    private final DogMapper mapper = new DogMapper();

    @Test
    void entityToResponseDto_null_returnsNull() {
        assertNull(mapper.entityToResponseDto(null));
    }

    @Test
    void createDtoToNewEntity_maps() {
        DogCreateDto dto = new DogCreateDto();
        dto.setName("N");
        dto.setDogCode("D1");
        dto.setGender(Gender.MALE);
        dto.setUnitCode("UC");
        dto.setUnitName("Unit");
        DogStatus st = new DogStatus();
        st.setId(1L);
        Breed breed = new Breed();
        breed.setId(2L);
        Dog dog = mapper.createDtoToNewEntity(dto, st, null, breed);
        assertEquals("D1", dog.getDogCode());
    }

    @Test
    void applyUpdateDtoToEntity_updates() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        DogUpdateDto dto = new DogUpdateDto();
        dto.setName("X");
        dto.setGender(Gender.FEMALE);
        dto.setDogStatusId(1L);
        dto.setDeath(false);
        DogStatus st = new DogStatus();
        st.setId(1L);
        mapper.applyUpdateDtoToEntity(dog, dto, st, null, null);
        assertEquals("X", dog.getName());
    }
}
