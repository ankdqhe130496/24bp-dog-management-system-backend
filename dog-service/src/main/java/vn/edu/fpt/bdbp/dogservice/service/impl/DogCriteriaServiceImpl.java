package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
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
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }

        Criteria criteria = criteriaRepository.findById(dto.getCriteriaId())
                .orElseThrow(() -> new BadRequestException("Không tìm thấy tiêu chí với id: " + dto.getCriteriaId()));

        //check duplicate dog and criteria existed or not
        if (dogCriteriaRepository.findByDog_DogCodeAndCriteria_Id(dogCode, dto.getCriteriaId()).isPresent()) {
            throw new BadRequestException("Tiêu chí này đã được gán cho chó.");
        }

        assertScoreInRange(dto.getScoreScale(), criteria);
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
                .orElseThrow(() -> new BadRequestException("Không tìm thấy bản ghi tiêu chí chó với id: " + dogCriteriaId));
        if (dc.getDog() == null || !dogCode.equals(dc.getDog().getDogCode())) {
            throw new BadRequestException("Bản ghi tiêu chí chó không thuộc chó này.");
        }
        dogCriteriaRepository.delete(dc);
    }

    /**
     * Cập nhật scoreScale cho bản ghi dog-criteria.
     */
    @Override
    public DogCriteriaResponseDto updateScoreScale(String dogCode, Long dogCriteriaId, DogCriteriaUpdateScoreDto dto) {
        DogCriteria dc = dogCriteriaRepository.findById(dogCriteriaId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy bản ghi tiêu chí chó với id: " + dogCriteriaId));
        if (dc.getDog() == null || !dogCode.equals(dc.getDog().getDogCode())) {
            throw new BadRequestException("Bản ghi tiêu chí chó không thuộc chó này.");
        }
        Criteria criteria = dc.getCriteria();
        if (criteria == null) {
            throw new BadRequestException("Không tìm thấy tiêu chí gắn với bản ghi id: " + dogCriteriaId);
        }
        assertScoreInRange(dto.getScoreScale(), criteria);
        dogCriteriaMapper.applyUpdateScoreDto(dc, dto);
        DogCriteria saved = dogCriteriaRepository.save(dc);
        return dogCriteriaMapper.entityToResponseDto(saved);
    }

    private static void assertScoreInRange(Integer score, Criteria criteria) {
        if (score == null) {
            throw new BadRequestException("Điểm không được để trống.");
        }
        if (criteria.getMaxScore() == null) {
            throw new BadRequestException("Tiêu chí chưa cấu hình điểm tối đa.");
        }
        if (score < 0 || score > criteria.getMaxScore()) {
            throw new BadRequestException(
                    String.format("Điểm phải từ 0 đến %d (theo tiêu chí).", criteria.getMaxScore()));
        }
    }
}
