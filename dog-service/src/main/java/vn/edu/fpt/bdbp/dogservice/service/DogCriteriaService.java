package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCriteriaUpdateScoreDto;

import java.util.List;

/**
 * Service gán tiêu chí cho chó (bảng nối DogCriteria).
 */
public interface DogCriteriaService {

    /** Danh sách tiêu chí đã gán cho chó theo dogCode. */
    List<DogCriteriaResponseDto> getCriteriaByDogCode(String dogCode);

    /** Gán một tiêu chí cho chó. */
    DogCriteriaResponseDto addCriteriaToDog(String dogCode, DogCriteriaCreateDto dto);

    /** Bỏ gán tiêu chí khỏi chó (xóa bản ghi DogCriteria). */
    void removeCriteriaFromDog(String dogCode, Long dogCriteriaId);

    /** Cập nhật điểm (scoreScale) cho một bản ghi DogCriteria đã tồn tại. */
    DogCriteriaResponseDto updateScoreScale(String dogCode, Long dogCriteriaId, DogCriteriaUpdateScoreDto dto);
}
