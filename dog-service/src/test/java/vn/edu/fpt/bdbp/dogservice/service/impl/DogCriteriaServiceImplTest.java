package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.mapper.DogCriteriaMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogHistoryMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogCriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DogCriteriaServiceImplTest {

    @Mock
    private DogCriteriaRepository dogCriteriaRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private CriteriaRepository criteriaRepository;
    @Mock
    private DogCriteriaMapper dogCriteriaMapper;
    @Mock
    private DogHistoryMapper dogHistoryMapper;
    @Mock
    private DogHistoryRepository dogHistoryRepository;

    @InjectMocks
    private DogCriteriaServiceImpl service;

    @Test
    void getCriteriaByDogCode_maps() {
        when(dogCriteriaRepository.findByDog_DogCodeOrderByIdAsc("D1")).thenReturn(Collections.emptyList());
        assertTrue(service.getCriteriaByDogCode("D1").isEmpty());
    }

    @Test
    void addCriteriaToDog_dogNotFound_throws() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);
        assertThrows(BadRequestException.class,
                () -> service.addCriteriaToDog("X", new DogCriteriaCreateDto(1L, 1)));
    }

    @Test
    void addCriteriaToDog_newRow_saves() {
        Dog dog = dog();
        Criteria criteria = criteria(10);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(criteria));
        when(dogCriteriaRepository.findByDog_DogCodeAndCriteria_Id("D1", 1L)).thenReturn(Optional.empty());

        DogCriteria entity = new DogCriteria();
        when(dogCriteriaMapper.createDtoToEntity(any(), eq(dog), eq(criteria))).thenReturn(entity);
        when(dogCriteriaRepository.save(entity)).thenReturn(entity);
        when(dogCriteriaMapper.entityToResponseDto(entity)).thenReturn(new DogCriteriaResponseDto());
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());

        DogCriteriaCreateDto dto = new DogCriteriaCreateDto(1L, 5);
        assertNotNull(service.addCriteriaToDog("D1", dto));
        verify(dogHistoryRepository).save(any(DogHistory.class));
    }

    @Test
    void removeCriteriaFromDog_wrongDog_throws() {
        DogCriteria dc = new DogCriteria();
        Dog d = new Dog();
        d.setDogCode("OTHER");
        dc.setDog(d);
        when(dogCriteriaRepository.findById(9L)).thenReturn(Optional.of(dc));

        assertThrows(BadRequestException.class, () -> service.removeCriteriaFromDog("D1", 9L));
    }

    @Test
    void addCriteriaToDog_criteriaNotFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(dog());
        when(criteriaRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class,
                () -> service.addCriteriaToDog("D1", new DogCriteriaCreateDto(99L, 1)));
    }

    @Test
    void addCriteriaToDog_scoreNull_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(dog());
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(criteria(10)));
        DogCriteriaCreateDto dto = new DogCriteriaCreateDto();
        dto.setCriteriaId(1L);
        dto.setScoreScale(null);
        assertThrows(BadRequestException.class, () -> service.addCriteriaToDog("D1", dto));
    }

    @Test
    void addCriteriaToDog_scoreOutOfRange_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(dog());
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(criteria(5)));
        assertThrows(BadRequestException.class,
                () -> service.addCriteriaToDog("D1", new DogCriteriaCreateDto(1L, 99)));
    }

    @Test
    void addCriteriaToDog_criteriaMaxScoreNull_throws() {
        Criteria c = new Criteria();
        c.setId(1L);
        c.setMaxScore(null);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog());
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(c));
        assertThrows(BadRequestException.class,
                () -> service.addCriteriaToDog("D1", new DogCriteriaCreateDto(1L, 1)));
    }

    @Test
    void addCriteriaToDog_updatesExistingRow() {
        Dog dog = dog();
        Criteria criteria = criteria(10);
        DogCriteria existing = new DogCriteria();
        existing.setScoreScale(2);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(criteria));
        when(dogCriteriaRepository.findByDog_DogCodeAndCriteria_Id("D1", 1L)).thenReturn(Optional.of(existing));
        when(dogCriteriaRepository.save(existing)).thenReturn(existing);
        when(dogCriteriaMapper.entityToResponseDto(existing)).thenReturn(new DogCriteriaResponseDto());
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());

        DogCriteriaCreateDto dto = new DogCriteriaCreateDto(1L, 7);
        assertNotNull(service.addCriteriaToDog("D1", dto));
        verify(dogCriteriaRepository).save(existing);
    }

    @Test
    void removeCriteriaFromDog_notFound_throws() {
        when(dogCriteriaRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> service.removeCriteriaFromDog("D1", 9L));
    }

    @Test
    void removeCriteriaFromDog_success() {
        DogCriteria dc = new DogCriteria();
        Dog d = dog();
        dc.setDog(d);
        dc.setScoreScale(5);
        Criteria c = criteria(10);
        dc.setCriteria(c);
        when(dogCriteriaRepository.findById(9L)).thenReturn(Optional.of(dc));
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());

        service.removeCriteriaFromDog("D1", 9L);

        verify(dogCriteriaRepository).delete(dc);
    }

    @Test
    void updateScoreScale_success() {
        DogCriteria dc = new DogCriteria();
        Dog d = dog();
        dc.setDog(d);
        Criteria c = criteria(10);
        dc.setCriteria(c);
        dc.setScoreScale(3);
        when(dogCriteriaRepository.findById(9L)).thenReturn(Optional.of(dc));
        when(dogCriteriaRepository.save(dc)).thenReturn(dc);
        when(dogCriteriaMapper.entityToResponseDto(dc)).thenReturn(new DogCriteriaResponseDto());
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());
        DogCriteriaUpdateScoreDto dto = new DogCriteriaUpdateScoreDto();
        dto.setScoreScale(4);

        assertNotNull(service.updateScoreScale("D1", 9L, dto));
    }

    @Test
    void updateScoreScale_criteriaNull_throws() {
        DogCriteria dc = new DogCriteria();
        Dog d = new Dog();
        d.setDogCode("D1");
        dc.setDog(d);
        dc.setCriteria(null);
        when(dogCriteriaRepository.findById(9L)).thenReturn(Optional.of(dc));

        DogCriteriaUpdateScoreDto dto = new DogCriteriaUpdateScoreDto();
        dto.setScoreScale(1);
        assertThrows(BadRequestException.class, () -> service.updateScoreScale("D1", 9L, dto));
    }

    private static Dog dog() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        DogStatus st = new DogStatus();
        st.setId(1L);
        dog.setDogStatus(st);
        return dog;
    }

    private static Criteria criteria(int max) {
        Criteria c = new Criteria();
        c.setId(1L);
        c.setMaxScore(max);
        return c;
    }
}
