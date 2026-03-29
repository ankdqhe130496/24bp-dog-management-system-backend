package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingStatusUpdateDto;

import java.util.List;

public interface BreedingStatusService {

    List<BreedingStatusResponseDto> getAll();

    BreedingStatusResponseDto getById(Long id);

    BreedingStatusResponseDto create(BreedingStatusCreateDto dto);

    BreedingStatusResponseDto update(Long id, BreedingStatusUpdateDto dto);

    void delete(Long id);
}

