package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;
import vn.edu.fpt.bdbp.dogservice.mapper.DogCriteriaMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogCriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogCriteriaService;

import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service xử lý nghiệp vụ gán tiêu chí đánh giá cho từng chó.
 */
public class DogCriteriaServiceImpl implements DogCriteriaService {

    private final DogCriteriaRepository dogCriteriaRepository;
    private final DogRepository dogRepository;
    private final CriteriaRepository criteriaRepository;
    private final DogCriteriaMapper dogCriteriaMapper;

    public DogCriteriaServiceImpl(DogCriteriaRepository dogCriteriaRepository,
                                  DogRepository dogRepository,
                                  CriteriaRepository criteriaRepository,
                                  DogCriteriaMapper dogCriteriaMapper) {
        this.dogCriteriaRepository = dogCriteriaRepository;
        this.dogRepository = dogRepository;
        this.criteriaRepository = criteriaRepository;
        this.dogCriteriaMapper = dogCriteriaMapper;
    }

    /**
     * Lấy danh sách tiêu chí đã gán cho chó theo dogCode.
     */
    @Override
    public List<DogCriteriaResponseDto> getCriteriaByDogCode(String dogCode) {
        return dogCriteriaRepository.findByDog_DogCodeOrderByIdAsc(dogCode).stream()
                .map(dogCriteriaMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Gán một tiêu chí vào chó, kèm kiểm tra trùng lặp.
     */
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

        DogCriteria dogCri = dogCriteriaMapper.createDtoToEntity(dto, dog, criteria);
        DogCriteria saved = dogCriteriaRepository.save(dogCri);
        return dogCriteriaMapper.entityToResponseDto(saved);
    }

    /**
     * Bỏ gán một tiêu chí khỏi chó.
     */
    @Override
    public void removeCriteriaFromDog(String dogCode, Long dogCriteriaId) {
        DogCriteria dc = dogCriteriaRepository.findById(dogCriteriaId)
                .orElseThrow(() -> new RuntimeException("DogCriteria not found with id: " + dogCriteriaId));
        if (dc.getDog() == null || !dogCode.equals(dc.getDog().getDogCode())) {
            throw new RuntimeException("DogCriteria does not belong to this dog");
        }
        dogCriteriaRepository.delete(dc);
    }

    /**
     * Cập nhật scoreScale cho bản ghi dog-criteria.
     */
    @Override
    public DogCriteriaResponseDto updateScoreScale(String dogCode, Long dogCriteriaId, DogCriteriaUpdateScoreDto dto) {
        DogCriteria dc = dogCriteriaRepository.findById(dogCriteriaId)
                .orElseThrow(() -> new RuntimeException("DogCriteria not found with id: " + dogCriteriaId));
        if (dc.getDog() == null || !dogCode.equals(dc.getDog().getDogCode())) {
            throw new RuntimeException("DogCriteria does not belong to this dog");
        }
        dogCriteriaMapper.applyUpdateScoreDto(dc, dto);
        DogCriteria saved = dogCriteriaRepository.save(dc);
        return dogCriteriaMapper.entityToResponseDto(saved);
    }
}
