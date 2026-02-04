package vn.edu.fpt.bdbp.dogservice.service.impl;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;

@Service
@NoArgsConstructor
public class DogServiceImpl implements DogService {
    private DogRepository dogRepository;

    @Override
    public List<Dog> getAllDog() {
        return List.of();
    }

    @Override
    public Dog getByDogId(Long id) {
        return null;
    }

    @Override
    public Dog getByDogCode(String dogCode) {
        return null;
    }

    @Override
    public Dog createDog(DogCreateDto dto) {
        return null;
    }

    @Override
    public Dog updateDog(Long id, DogUpdateDto dto) {
        Dog dog = getByDogId(id);


        return null;
    }

    @Override
    public Dog updateDogStatus(Long dogId, Long statusId) {
        return null;
    }
}
