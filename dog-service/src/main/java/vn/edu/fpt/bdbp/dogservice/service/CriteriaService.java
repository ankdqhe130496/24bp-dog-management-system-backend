package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.CriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CriteriaUpdateDto;

import java.util.List;

/**
 * Service danh mục tiêu chí đánh giá.
 */
public interface CriteriaService {

    /** Lấy tất cả tiêu chí. */
    List<CriteriaResponseDto> getAllCriteria();

    /** Lấy tiêu chí theo id. */
    CriteriaResponseDto getByCriteriaId(Long id);

    CriteriaResponseDto create(CriteriaCreateDto dto);

    CriteriaResponseDto update(Long id, CriteriaUpdateDto dto);

    void delete(Long id);
}
