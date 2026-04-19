package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogCriteria;
import vn.edu.fpt.bdbp.dogservice.mapper.CriteriaMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogCriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.CriteriaService;

import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service cung cấp dữ liệu danh mục tiêu chí đánh giá.
 */
public class CriteriaServiceImpl implements CriteriaService {

    private final CriteriaRepository criteriaRepository;
    private final DogCriteriaRepository dogCriteriaRepository;
    private final DogRepository dogRepository;
    private final CriteriaMapper criteriaMapper;

    public CriteriaServiceImpl(CriteriaRepository criteriaRepository,
                               DogCriteriaRepository dogCriteriaRepository,
                               DogRepository dogRepository,
                               CriteriaMapper criteriaMapper) {
        this.criteriaRepository = criteriaRepository;
        this.dogCriteriaRepository = dogCriteriaRepository;
        this.dogRepository = dogRepository;
        this.criteriaMapper = criteriaMapper;
    }

    /**
     * Lấy danh sách toàn bộ tiêu chí.
     */
    @Override
    public List<CriteriaResponseDto> getAllCriteria() {
        return criteriaRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream()
                .map(criteriaMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Lấy chi tiết tiêu chí theo id.
     */
    @Override
    public CriteriaResponseDto getByCriteriaId(Long id) {
        Criteria c = criteriaRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy tiêu chí với id: " + id));
        return criteriaMapper.entityToResponseDto(c);
    }

    @Override
    public CriteriaResponseDto create(CriteriaCreateDto dto) {
        Criteria entity = criteriaMapper.createDtoToEntity(dto);
        Criteria saved = criteriaRepository.save(entity);
        List<DogCriteria> links = new java.util.ArrayList<>();
        for (Dog dog : dogRepository.findAll()) {
            DogCriteria dc = new DogCriteria();
            dc.setDog(dog);
            dc.setCriteria(saved);
            dc.setScoreScale(0);
            links.add(dc);
        }
        if (!links.isEmpty()) {
            dogCriteriaRepository.saveAll(links);
        }
        return criteriaMapper.entityToResponseDto(saved);
    }

    @Override
    public CriteriaResponseDto update(Long id, CriteriaUpdateDto dto) {
        Criteria entity = criteriaRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy tiêu chí với id: " + id));
        Integer newMax = dto.getMaxScore();
        if (newMax != null) {
            for (DogCriteria dc : dogCriteriaRepository.findByCriteria_Id(id)) {
                if (dc.getScoreScale() != null && dc.getScoreScale() > newMax) {
                    throw new BadRequestException(
                            String.format(
                                    "Không thể đặt điểm tối đa %d: đã có chó được %d điểm ở tiêu chí này.",
                                    newMax, dc.getScoreScale()));
                }
            }
        }
        criteriaMapper.applyUpdateDtoToEntity(entity, dto);
        return criteriaMapper.entityToResponseDto(criteriaRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        Criteria entity = criteriaRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy tiêu chí với id: " + id));
        try {
            criteriaRepository.delete(entity);
        } catch (DataIntegrityViolationException e) {
            throw new BadRequestException(
                    "Không xóa được tiêu chí: vẫn đang được tiêu chí chó tham chiếu (id: " + id + ").", e);
        }
    }
}
