package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;

import java.util.List;

public interface DogStatusService {

    List<DogStatusResponseDto> getAll();

    DogStatusResponseDto getById(Long id);

    DogStatusResponseDto create(DogStatusCreateDto dto);

    DogStatusResponseDto update(Long id, DogStatusUpdateDto dto);

    void delete(Long id);
}
