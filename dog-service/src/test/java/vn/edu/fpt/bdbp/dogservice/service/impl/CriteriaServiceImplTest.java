package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;
import vn.edu.fpt.bdbp.dogservice.mapper.CriteriaMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogCriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CriteriaServiceImplTest {

    @Mock
    private CriteriaRepository criteriaRepository;
    @Mock
    private DogCriteriaRepository dogCriteriaRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private CriteriaMapper criteriaMapper;

    @InjectMocks
    private CriteriaServiceImpl criteriaService;

    @Test
    void getAllCriteria_returnsMapped() {
        Criteria c = new Criteria();
        when(criteriaRepository.findAll(any(Sort.class))).thenReturn(List.of(c));
        when(criteriaMapper.entityToResponseDto(c)).thenReturn(new CriteriaResponseDto());

        assertEquals(1, criteriaService.getAllCriteria().size());
    }

    @Test
    void getByCriteriaId_notFound_throws() {
        when(criteriaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> criteriaService.getByCriteriaId(1L));
    }

    @Test
    void getByCriteriaId_found_returnsDto() {
        Criteria c = new Criteria();
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(c));
        when(criteriaMapper.entityToResponseDto(c)).thenReturn(new CriteriaResponseDto());

        assertNotNull(criteriaService.getByCriteriaId(1L));
    }

    @Test
    void create_noDogs_savesCriteriaOnly() {
        CriteriaCreateDto dto = new CriteriaCreateDto();
        Criteria entity = new Criteria();
        Criteria saved = new Criteria();
        when(criteriaMapper.createDtoToEntity(dto)).thenReturn(entity);
        when(criteriaRepository.save(entity)).thenReturn(saved);
        when(dogRepository.findAll()).thenReturn(Collections.emptyList());
        when(criteriaMapper.entityToResponseDto(saved)).thenReturn(new CriteriaResponseDto());

        criteriaService.create(dto);

        verify(dogCriteriaRepository, never()).saveAll(any());
    }

    @Test
    void update_notFound_throws() {
        when(criteriaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> criteriaService.update(1L, new CriteriaUpdateDto()));
    }

    @Test
    void delete_notFound_throws() {
        when(criteriaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> criteriaService.delete(1L));
    }

    @Test
    void delete_found_callsDelete() {
        Criteria entity = new Criteria();
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(entity));

        criteriaService.delete(1L);

        verify(criteriaRepository).delete(entity);
    }

    @Test
    void delete_dataIntegrity_throwsBadRequest() {
        Criteria entity = new Criteria();
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(entity));
        doThrow(new DataIntegrityViolationException("fk")).when(criteriaRepository).delete(entity);

        assertThrows(BadRequestException.class, () -> criteriaService.delete(1L));
    }

    @Test
    void create_withDogs_createsLinks() {
        CriteriaCreateDto dto = new CriteriaCreateDto();
        Criteria entity = new Criteria();
        Criteria saved = new Criteria();
        saved.setId(1L);
        Dog dog = new Dog();
        when(criteriaMapper.createDtoToEntity(dto)).thenReturn(entity);
        when(criteriaRepository.save(entity)).thenReturn(saved);
        when(dogRepository.findAll()).thenReturn(List.of(dog));
        when(criteriaMapper.entityToResponseDto(saved)).thenReturn(new CriteriaResponseDto());

        criteriaService.create(dto);

        verify(dogCriteriaRepository).saveAll(anyList());
    }

    @Test
    void update_maxScoreLowerThanExistingScore_throws() {
        Criteria entity = new Criteria();
        entity.setId(1L);
        DogCriteria dc = new DogCriteria();
        dc.setScoreScale(8);
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(dogCriteriaRepository.findByCriteria_Id(1L)).thenReturn(List.of(dc));
        CriteriaUpdateDto dto = new CriteriaUpdateDto();
        dto.setCriteriaName("C");
        dto.setMaxScore(5);

        assertThrows(BadRequestException.class, () -> criteriaService.update(1L, dto));
    }

    @Test
    void update_success() {
        Criteria entity = new Criteria();
        entity.setId(1L);
        when(criteriaRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(dogCriteriaRepository.findByCriteria_Id(1L)).thenReturn(Collections.emptyList());
        when(criteriaRepository.save(entity)).thenReturn(entity);
        when(criteriaMapper.entityToResponseDto(entity)).thenReturn(new CriteriaResponseDto());
        CriteriaUpdateDto dto = new CriteriaUpdateDto();
        dto.setCriteriaName("C");
        dto.setMaxScore(10);

        assertNotNull(criteriaService.update(1L, dto));
        verify(criteriaMapper).applyUpdateDtoToEntity(entity, dto);
    }
}
