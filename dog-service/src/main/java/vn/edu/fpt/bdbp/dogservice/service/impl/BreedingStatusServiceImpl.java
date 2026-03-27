package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatus;
import vn.edu.fpt.bdbp.dogservice.mapper.BreedingStatusMapper;
import vn.edu.fpt.bdbp.dogservice.repository.BreedingStatusRepository;
import vn.edu.fpt.bdbp.dogservice.service.BreedingStatusService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BreedingStatusServiceImpl implements BreedingStatusService {

    private final BreedingStatusRepository breedingStatusRepository;
    private final BreedingStatusMapper breedingStatusMapper;

    public BreedingStatusServiceImpl(BreedingStatusRepository breedingStatusRepository,
                                     BreedingStatusMapper breedingStatusMapper) {
        this.breedingStatusRepository = breedingStatusRepository;
        this.breedingStatusMapper = breedingStatusMapper;
    }

    @Override
    public List<BreedingStatusResponseDto> getAll() {
        return breedingStatusRepository.findAll().stream()
                .map(breedingStatusMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public BreedingStatusResponseDto getById(Long id) {
        BreedingStatus entity = breedingStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Breeding status not found with id: " + id));
        return breedingStatusMapper.entityToResponseDto(entity);
    }

    @Override
    public BreedingStatusResponseDto create(BreedingStatusCreateDto dto) {
        BreedingStatus entity = breedingStatusMapper.createDtoToEntity(dto);
        return breedingStatusMapper.entityToResponseDto(breedingStatusRepository.save(entity));
    }

    @Override
    public BreedingStatusResponseDto update(Long id, BreedingStatusUpdateDto dto) {
        BreedingStatus entity = breedingStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Breeding status not found with id: " + id));
        breedingStatusMapper.applyUpdateDtoToEntity(entity, dto);
        return breedingStatusMapper.entityToResponseDto(breedingStatusRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        BreedingStatus entity = breedingStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Breeding status not found with id: " + id));
        breedingStatusRepository.delete(entity);
    }
}

