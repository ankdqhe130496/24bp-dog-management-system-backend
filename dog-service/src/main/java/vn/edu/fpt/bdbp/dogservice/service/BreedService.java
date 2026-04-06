package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;

import java.util.List;

public interface BreedService {

    List<BreedResponseDto> getAll();

    BreedResponseDto getById(Long id);

    BreedResponseDto create(BreedCreateDto dto);

    BreedResponseDto update(Long id, BreedUpdateDto dto);

    void delete(Long id);
}
