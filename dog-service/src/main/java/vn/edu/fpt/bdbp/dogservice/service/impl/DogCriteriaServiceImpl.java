package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;
import vn.edu.fpt.bdbp.dogservice.repository.CriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogCriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogCriteriaService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DogCriteriaServiceImpl implements DogCriteriaService {

    private final DogCriteriaRepository dogCriteriaRepository;
    private final DogRepository dogRepository;
    private final CriteriaRepository criteriaRepository;

    public DogCriteriaServiceImpl(DogCriteriaRepository dogCriteriaRepository,
                                  DogRepository dogRepository,
                                  CriteriaRepository criteriaRepository) {
        this.dogCriteriaRepository = dogCriteriaRepository;
        this.dogRepository = dogRepository;
        this.criteriaRepository = criteriaRepository;
    }

    @Override
    public List<DogCriteriaResponseDto> getCriteriaByDogCode(String dogCode) {
        return dogCriteriaRepository.findByDog_DogCodeOrderByIdAsc(dogCode).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DogCriteriaResponseDto addCriteriaToDog(String dogCode, DogCriteriaCreateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) throw new RuntimeException("Dog not found with dogCode: " + dogCode);

        Criteria criteria = criteriaRepository.findById(dto.getCriteriaId())
                .orElseThrow(() -> new RuntimeException("Criteria not found with id: " + dto.getCriteriaId()));

        //check duplicate dog and criteria existed or not
        if (dogCriteriaRepository.findByDog_DogCodeAndCriteria_Id(dogCode, dto.getCriteriaId()).isPresent()) {
            throw new RuntimeException("Criteria already assigned to this dog");
        }

        DogCriteria dogCri = new DogCriteria();
        dogCri.setDog(dog);
        dogCri.setCriteria(criteria);
        dogCri.setScoreScale(dto.getScoreScale());
        DogCriteria saved = dogCriteriaRepository.save(dogCri);
        return toDto(saved);
    }

    @Override
    public void removeCriteriaFromDog(String dogCode, Long dogCriteriaId) {
        DogCriteria dc = dogCriteriaRepository.findById(dogCriteriaId)
                .orElseThrow(() -> new RuntimeException("DogCriteria not found with id: " + dogCriteriaId));
        if (dc.getDog() == null || !dogCode.equals(dc.getDog().getDogCode())) {
            throw new RuntimeException("DogCriteria does not belong to this dog");
        }
        dogCriteriaRepository.delete(dc);
    }

    @Override
    public DogCriteriaResponseDto updateScoreScale(String dogCode, Long dogCriteriaId, DogCriteriaUpdateScoreDto dto) {
        DogCriteria dc = dogCriteriaRepository.findById(dogCriteriaId)
                .orElseThrow(() -> new RuntimeException("DogCriteria not found with id: " + dogCriteriaId));
        if (dc.getDog() == null || !dogCode.equals(dc.getDog().getDogCode())) {
            throw new RuntimeException("DogCriteria does not belong to this dog");
        }
        dc.setScoreScale(dto.getScoreScale());
        DogCriteria saved = dogCriteriaRepository.save(dc);
        return toDto(saved);
    }

    private DogCriteriaResponseDto toDto(DogCriteria dc) {
        return new DogCriteriaResponseDto(
                dc.getId(),
                dc.getCriteria() != null ? dc.getCriteria().getId() : null,
                dc.getCriteria() != null ? dc.getCriteria().getCriteriaName() : null,
                dc.getScoreScale(),
                dc.getDog() != null ? dc.getDog().getDogCode() : null
        );
    }
}
