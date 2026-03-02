package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DogServiceImpl implements DogService {
    private final DogRepository dogRepository;
    private final CoupleRepository coupleRepository;
    private final DogStatusRepository dogStatusRepository;

    public DogServiceImpl(DogRepository dogRepository, CoupleRepository coupleRepository, DogStatusRepository dogStatusRepository) {
        this.dogRepository = dogRepository;
        this.coupleRepository = coupleRepository;
        this.dogStatusRepository = dogStatusRepository;
    }

    @Override
    public List<DogResponseDto> getAllDog() {
        return dogRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public DogResponseDto getByDogId(Long id) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));
        return toResponseDto(dog);
    }

    @Override
    public DogResponseDto getByDogCode(String dogCode) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }
        return toResponseDto(dog);
    }

    @Override
    public DogResponseDto createDog(DogCreateDto dto) {
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));

        Dog dog = new Dog();
        dog.setName(dto.getName());
        dog.setBirthDate(dto.getBirthDate());
        dog.setDogCode(dto.getDogCode());
        dog.setDogStatus(status);
        dog.setUnitCode(dto.getUnitCode());
        dog.setUnitName(dto.getUnitName());
        dog.setBirthPlace(dto.getBirthPlace());
        dog.setMajorCode(dto.getMajorCode());
        dog.setMajorName(dto.getMajorName());
        dog.setCaretaker(dto.getCaretaker());

        if (dto.getCoupleId() != null) {
            Couple couple = coupleRepository.findById(dto.getCoupleId())
                    .orElseThrow(() -> new RuntimeException("Couple not found"));
            dog.setCouple(couple);
        }

        Dog saved = dogRepository.save(dog);
        return toResponseDto(saved);
    }

    @Override
    public DogResponseDto updateDog(Long id, DogUpdateDto dto) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));

        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));

        dog.setName(dto.getName());
        dog.setBirthDate(dto.getBirthDate());
        dog.setDogStatus(status);
        dog.setUnitCode(dto.getUnitCode());
        dog.setUnitName(dto.getUnitName());
        dog.setBirthPlace(dto.getBirthPlace());
        dog.setMajorCode(dto.getMajorCode());
        dog.setMajorName(dto.getMajorName());
        dog.setCaretaker(dto.getCaretaker());

        if (dto.getCoupleId() != null) {
            Couple couple = coupleRepository.findById(dto.getCoupleId())
                    .orElseThrow(() -> new RuntimeException("Couple not found"));
            dog.setCouple(couple);
        } else {
            dog.setCouple(null);
        }

        Dog saved = dogRepository.save(dog);
        return toResponseDto(saved);
    }

    @Override
    public DogResponseDto updateDogStatus(Long dogId, Long statusId) {
        Dog dog = dogRepository.findById(dogId).orElseThrow(() -> new RuntimeException("Dog not found"));
        DogStatus status = dogStatusRepository.findById(statusId)
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        dog.setDogStatus(status);
        Dog saved = dogRepository.save(dog);
        return toResponseDto(saved);
    }

    private DogResponseDto toResponseDto(Dog dog) {
        return new DogResponseDto(
                dog.getId(),
                dog.getName(),
                dog.getDogCode(),
                dog.getBirthDate(),
                dog.getDogStatus() != null ? dog.getDogStatus().getId() : null,
                dog.getCouple() != null ? dog.getCouple().getId() : null,
                dog.getUnitCode(),
                dog.getUnitName(),
                dog.getBirthPlace(),
                dog.getMajorCode(),
                dog.getMajorName(),
                dog.getCaretaker(),
                dog.isDeath()
        );
    }
}
