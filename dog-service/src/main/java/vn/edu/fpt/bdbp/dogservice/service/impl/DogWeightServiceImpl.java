package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogWeight;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogWeightRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogWeightService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DogWeightServiceImpl implements DogWeightService {
    private final DogWeightRepository dogWeightRepository;
    private final DogRepository dogRepository;

    public DogWeightServiceImpl(DogWeightRepository dogWeightRepository, DogRepository dogRepository) {
        this.dogWeightRepository = dogWeightRepository;
        this.dogRepository = dogRepository;
    }

    @Override
    public DogWeightResponseDto addWeight(String dogCode, DogWeightCreateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) throw new RuntimeException("Dog not found");
        DogWeight entity = new DogWeight();
        entity.setDog(dog);
        entity.setWeightDate(dto.getWeightDate());
        entity.setWeight(dto.getWeight());
        DogWeight saved = dogWeightRepository.save(entity);
        return toResponseDto(saved);
    }

    @Override
    public List<DogWeightResponseDto> getWeightsByDogCode(String dogCode) {
        return dogWeightRepository.findByDog_DogCodeOrderByWeightDateDesc(dogCode).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    private DogWeightResponseDto toResponseDto(DogWeight entity) {
        return new DogWeightResponseDto(
                entity.getDog() != null ? entity.getDog().getDogCode() : null,
                entity.getWeightDate(),
                entity.getWeight()
        );
    }
}
