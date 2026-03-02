package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;

import java.util.List;

public interface DogService {
    List<DogResponseDto> getAllDog();
    DogResponseDto getByDogId(Long id);
    DogResponseDto getByDogCode(String dogCode);

    DogResponseDto createDog(DogCreateDto dto);
    DogResponseDto updateDog(Long id, DogUpdateDto dto);
    DogResponseDto updateDogStatus(Long dogId, Long statusId);
}
