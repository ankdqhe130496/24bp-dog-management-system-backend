package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Achievement;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.mapper.AchievementMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogHistoryMapper;
import vn.edu.fpt.bdbp.dogservice.repository.AchievementRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AchievementServiceImplTest {

    @Mock
    private AchievementRepository achievementRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private AchievementMapper achievementMapper;
    @Mock
    private DogHistoryMapper dogHistoryMapper;
    @Mock
    private DogHistoryRepository dogHistoryRepository;

    @InjectMocks
    private AchievementServiceImpl achievementService;

    @Test
    void listByDogCode_dogNotFound_throws() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);

        assertThrows(BadRequestException.class, () -> achievementService.listByDogCode("X"));
    }

    @Test
    void listByDogCode_returnsList() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(achievementRepository.findByDog_DogCodeOrderByAchievedAtDesc("D1")).thenReturn(Collections.emptyList());

        assertTrue(achievementService.listByDogCode("D1").isEmpty());
    }

    @Test
    void create_savesHistory() {
        Dog dog = dogWithStatus();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);

        AchievementCreateDto dto = new AchievementCreateDto();
        dto.setTitle("T");
        dto.setAchievedAt(LocalDateTime.now());

        Achievement entity = new Achievement();
        Achievement saved = new Achievement();
        saved.setTitle("T");
        when(achievementMapper.toEntity(dto, dog)).thenReturn(entity);
        when(achievementRepository.save(entity)).thenReturn(saved);
        when(achievementMapper.toDto(saved)).thenReturn(new AchievementResponseDto());
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());

        achievementService.create("D1", dto);

        verify(dogHistoryRepository).save(any(DogHistory.class));
    }

    @Test
    void update_wrongDog_throws() {
        Dog dog = dogWithStatus();
        dog.setDogCode("D1");
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);

        Achievement other = new Achievement();
        other.setDog(new Dog());
        other.getDog().setDogCode("OTHER");

        when(achievementRepository.findById(5L)).thenReturn(Optional.of(other));

        assertThrows(BadRequestException.class,
                () -> achievementService.update("D1", 5L, new AchievementUpdateDto()));
    }

    @Test
    void update_achievementNotFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(dogWithStatus());
        when(achievementRepository.findById(5L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class,
                () -> achievementService.update("D1", 5L, updateDto()));
    }

    @Test
    void update_achievementDogNull_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(dogWithStatus());
        Achievement ach = new Achievement();
        ach.setDog(null);
        when(achievementRepository.findById(5L)).thenReturn(Optional.of(ach));
        assertThrows(BadRequestException.class,
                () -> achievementService.update("D1", 5L, updateDto()));
    }

    @Test
    void update_success_savesHistory() {
        Dog dog = dogWithStatus();
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        Achievement ach = new Achievement();
        ach.setDog(dog);
        ach.setTitle("Old");
        when(achievementRepository.findById(5L)).thenReturn(Optional.of(ach));
        Achievement saved = new Achievement();
        saved.setTitle("New");
        when(achievementRepository.save(ach)).thenReturn(saved);
        when(achievementMapper.toDto(saved)).thenReturn(new AchievementResponseDto());
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());

        achievementService.update("D1", 5L, updateDto());

        verify(dogHistoryRepository).save(any(DogHistory.class));
    }

    @Test
    void delete_achievementNotFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(dogWithStatus());
        when(achievementRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> achievementService.delete("D1", 9L));
    }

    @Test
    void delete_callsRepository() {
        Dog dog = dogWithStatus();
        dog.setDogCode("D1");
        Achievement ach = new Achievement();
        ach.setDog(dog);

        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(achievementRepository.findById(5L)).thenReturn(Optional.of(ach));
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());

        achievementService.delete("D1", 5L);

        verify(achievementRepository).delete(ach);
    }

    private static Dog dogWithStatus() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        DogStatus st = new DogStatus();
        st.setId(1L);
        dog.setDogStatus(st);
        return dog;
    }

    private static AchievementUpdateDto updateDto() {
        AchievementUpdateDto dto = new AchievementUpdateDto();
        dto.setTitle("T");
        dto.setAchievedAt(LocalDateTime.now());
        return dto;
    }
}
