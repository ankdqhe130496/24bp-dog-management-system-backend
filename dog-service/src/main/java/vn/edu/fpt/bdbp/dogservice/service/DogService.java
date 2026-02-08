package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

import java.util.List;

public interface DogService {
    List<Dog> getAllDog();
    Dog getByDogId(Long id);
    Dog getByDogCode(String dogCode);


    Dog createDog(DogCreateDto dto);
    Dog updateDog(Long id, DogUpdateDto dto);


    Dog updateDogStatus(Long dogId, Long statusId);
}
