package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Criteria;
import vn.edu.fpt.bdbp.dogservice.mapper.CriteriaMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CriteriaRepository;
import vn.edu.fpt.bdbp.dogservice.service.CriteriaService;

import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service cung cấp dữ liệu danh mục tiêu chí đánh giá.
 */
public class CriteriaServiceImpl implements CriteriaService {

    private final CriteriaRepository criteriaRepository;
    private final CriteriaMapper criteriaMapper;

    public CriteriaServiceImpl(CriteriaRepository criteriaRepository,
                               CriteriaMapper criteriaMapper) {
        this.criteriaRepository = criteriaRepository;
        this.criteriaMapper = criteriaMapper;
    }

    /**
     * Lấy danh sách toàn bộ tiêu chí.
     */
    @Override
    public List<CriteriaResponseDto> getAllCriteria() {
        return criteriaRepository.findAll().stream()
                .map(criteriaMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Lấy chi tiết tiêu chí theo id.
     */
    @Override
    public CriteriaResponseDto getByCriteriaId(Long id) {
        Criteria c = criteriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Criteria not found with id: " + id));
        return criteriaMapper.entityToResponseDto(c);
    }
}
