package vn.edu.fpt.bdbp.dogservice.mapper;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Achievement;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AchievementMapperTest {

    private final AchievementMapper mapper = new AchievementMapper();

    @Test
    void toEntity_and_toDto() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        AchievementCreateDto c = new AchievementCreateDto();
        c.setTitle("T");
        c.setAchievedAt(LocalDateTime.now());
        Achievement e = mapper.toEntity(c, dog);
        e.setId(1L);
        assertNotNull(mapper.toDto(e));

        AchievementUpdateDto u = new AchievementUpdateDto();
        u.setTitle("T2");
        u.setAchievedAt(LocalDateTime.now());
        mapper.applyUpdate(e, u);
        assertEquals("T2", e.getTitle());
    }
}
