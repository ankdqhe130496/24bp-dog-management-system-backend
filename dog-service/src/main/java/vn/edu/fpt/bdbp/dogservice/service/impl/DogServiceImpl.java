package vn.edu.fpt.bdbp.dogservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;

@Service
public class DogServiceImpl implements DogService {
    private final DogRepository dogRepository;
    private final CoupleRepository coupleRepository;
    private final DogStatusRepository dogStatusRepository;

    public DogServiceImpl(DogRepository dogRepository, CoupleRepository coupleRepository, DogStatusRepository dogStatusRepository){
        this.dogRepository = dogRepository;
        this.coupleRepository = coupleRepository;
        this.dogStatusRepository = dogStatusRepository;
    }

    @Override
    public List<Dog> getAllDog() {
        return dogRepository.findAll();
    }

    @Override
    public Dog getByDogId(Long id) {
        return dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));
    }

    @Override
    public Dog getByDogCode(String dogCode) {

        Dog dog = dogRepository.findByDogCode(dogCode);
        if(dog == null){
            throw new RuntimeException("Dog not found");
        }
        return dog;
    }

    @Override
    public Dog createDog(DogCreateDto dto) {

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

        return dogRepository.save(dog);
    }

    @Override
    public Dog updateDog(Long id, DogUpdateDto dto) {
        Dog dog = getByDogId(id);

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
        }

        return dogRepository.save(dog);
    }

    @Override
    public Dog updateDogStatus(Long dogId, Long statusId) {
        Dog dog = getByDogId(dogId);

        DogStatus status = dogStatusRepository.findById(statusId)
                .orElseThrow(() -> new RuntimeException("Dog status not found"));

        dog.setDogStatus(status);
        return dogRepository.save(dog);
    }
}
