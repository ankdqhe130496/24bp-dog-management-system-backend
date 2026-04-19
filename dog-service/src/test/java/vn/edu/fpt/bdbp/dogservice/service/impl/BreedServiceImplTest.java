package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;
import vn.edu.fpt.bdbp.dogservice.mapper.BreedMapper;
import vn.edu.fpt.bdbp.dogservice.repository.BreedRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BreedServiceImplTest {

    @Mock
    private BreedRepository breedRepository;
    @Mock
    private BreedMapper breedMapper;

    @InjectMocks
    private BreedServiceImpl breedService;

    @Test
    void getAll_returnsMappedList() {
        Breed b = new Breed();
        when(breedRepository.findAll(any(Sort.class))).thenReturn(List.of(b));
        when(breedMapper.entityToResponseDto(b)).thenReturn(new BreedResponseDto());

        List<BreedResponseDto> out = breedService.getAll();

        assertEquals(1, out.size());
        verify(breedRepository).findAll(any(Sort.class));
    }

    @Test
    void getById_notFound_throws() {
        when(breedRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> breedService.getById(1L));
    }

    @Test
    void getById_found_returnsDto() {
        Breed b = new Breed();
        when(breedRepository.findById(1L)).thenReturn(Optional.of(b));
        when(breedMapper.entityToResponseDto(b)).thenReturn(new BreedResponseDto());

        assertNotNull(breedService.getById(1L));
    }

    @Test
    void create_savesAndReturnsDto() {
        BreedCreateDto dto = new BreedCreateDto();
        Breed entity = new Breed();
        when(breedMapper.createDtoToEntity(dto)).thenReturn(entity);
        when(breedRepository.save(entity)).thenReturn(entity);
        when(breedMapper.entityToResponseDto(entity)).thenReturn(new BreedResponseDto());

        assertNotNull(breedService.create(dto));
        verify(breedRepository).save(entity);
    }

    @Test
    void update_notFound_throws() {
        when(breedRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> breedService.update(1L, new BreedUpdateDto()));
    }

    @Test
    void update_found_saves() {
        Breed entity = new Breed();
        BreedUpdateDto dto = new BreedUpdateDto();
        when(breedRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(breedRepository.save(entity)).thenReturn(entity);
        when(breedMapper.entityToResponseDto(entity)).thenReturn(new BreedResponseDto());

        breedService.update(1L, dto);

        verify(breedMapper).applyUpdateDtoToEntity(entity, dto);
        verify(breedRepository).save(entity);
    }

    @Test
    void delete_notFound_throws() {
        when(breedRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BadRequestException.class, () -> breedService.delete(1L));
    }

    @Test
    void delete_found_callsRepositoryDelete() {
        Breed entity = new Breed();
        when(breedRepository.findById(1L)).thenReturn(Optional.of(entity));

        breedService.delete(1L);

        verify(breedRepository).delete(entity);
    }

    @Test
    void delete_dataIntegrity_throwsBadRequest() {
        Breed entity = new Breed();
        when(breedRepository.findById(1L)).thenReturn(Optional.of(entity));
        doThrow(new DataIntegrityViolationException("fk")).when(breedRepository).delete(entity);

        assertThrows(BadRequestException.class, () -> breedService.delete(1L));
    }
}
