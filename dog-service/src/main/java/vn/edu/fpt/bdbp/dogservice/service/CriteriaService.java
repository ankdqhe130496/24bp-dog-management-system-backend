package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.CriteriaResponseDto;

import java.util.List;

/**
 * Service danh mục tiêu chí đánh giá.
 */
public interface CriteriaService {

    /** Lấy tất cả tiêu chí. */
    List<CriteriaResponseDto> getAllCriteria();

    /** Lấy tiêu chí theo id. */
    CriteriaResponseDto getByCriteriaId(Long id);
}
