package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.mapper.DogStatusMapper;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DogStatusServiceImplTest {

    @Mock
    private DogStatusRepository dogStatusRepository;
    @Mock
    private DogStatusMapper dogStatusMapper;

    @InjectMocks
    private DogStatusServiceImpl dogStatusService;

    @Test
    void getAll_returnsMappedList() {
        DogStatus s = new DogStatus();
        when(dogStatusRepository.findAll(any(Sort.class))).thenReturn(List.of(s));
        when(dogStatusMapper.entityToResponseDto(s)).thenReturn(new DogStatusResponseDto());

        assertEquals(1, dogStatusService.getAll().size());
    }

    @Test
    void getById_notFound_throws() {
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> dogStatusService.getById(1L));
    }

    @Test
    void getById_found_returnsDto() {
        DogStatus s = new DogStatus();
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.of(s));
        when(dogStatusMapper.entityToResponseDto(s)).thenReturn(new DogStatusResponseDto());

        assertNotNull(dogStatusService.getById(1L));
    }

    @Test
    void create_saves() {
        DogStatusCreateDto dto = new DogStatusCreateDto();
        DogStatus entity = new DogStatus();
        when(dogStatusMapper.createDtoToEntity(dto)).thenReturn(entity);
        when(dogStatusRepository.save(entity)).thenReturn(entity);
        when(dogStatusMapper.entityToResponseDto(entity)).thenReturn(new DogStatusResponseDto());

        assertNotNull(dogStatusService.create(dto));
    }

    @Test
    void update_notFound_throws() {
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> dogStatusService.update(1L, new DogStatusUpdateDto()));
    }

    @Test
    void update_found_saves() {
        DogStatus entity = new DogStatus();
        DogStatusUpdateDto dto = new DogStatusUpdateDto();
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(dogStatusRepository.save(entity)).thenReturn(entity);
        when(dogStatusMapper.entityToResponseDto(entity)).thenReturn(new DogStatusResponseDto());

        dogStatusService.update(1L, dto);

        verify(dogStatusMapper).applyUpdateDtoToEntity(entity, dto);
    }

    @Test
    void delete_notFound_throws() {
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> dogStatusService.delete(1L));
    }

    @Test
    void delete_found_callsDelete() {
        DogStatus entity = new DogStatus();
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.of(entity));

        dogStatusService.delete(1L);

        verify(dogStatusRepository).delete(entity);
    }

    @Test
    void delete_dataIntegrity_throwsBadRequest() {
        DogStatus entity = new DogStatus();
        when(dogStatusRepository.findById(1L)).thenReturn(Optional.of(entity));
        doThrow(new DataIntegrityViolationException("fk")).when(dogStatusRepository).delete(entity);

        assertThrows(BadRequestException.class, () -> dogStatusService.delete(1L));
    }
}
