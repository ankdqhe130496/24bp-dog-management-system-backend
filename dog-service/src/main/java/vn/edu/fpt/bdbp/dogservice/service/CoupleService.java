package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.util.List;

public interface CoupleService {

    /**
     * Tạo cặp đôi mới.
     **/
    CoupleResponseDto createCouple(CoupleCreateDto dto);

    /**
     * Lấy chi tiết cặp đôi theo id.
     **/
    CoupleResponseDto getByCoupleId(Long id);

    /**
     * Lấy danh sách tất cả cặp đôi.
     **/
    List<CoupleResponseDto> getAllCouples();

    /**
     * Danh sách chó con thuộc cặp đôi (coupleId) kèm thông tin cặp.
     **/
    CoupleDogsResponseDto getDogsByCoupleId(Long coupleId);

    /**
     * Cập nhật trạng thái cặp đôi theo workflow.
     **/
    CoupleResponseDto updateCoupleStatus(Long coupleId, CoupleStatus newStatus);

    /**
     * Danh sách chó đực còn sống, workflow "Chó giống".
     * {@code breedId} null = không lọc giống; {@code keyword} null/blank = không lọc text (mã hoặc tên).
     */
    List<DogResponseDto> getBreedingMaleDogs(Long breedId, String keyword);

    /**
     * Danh sách chó cái còn sống, sẵn sàng phối, workflow "Chó giống".
     * {@code breedId} null = không lọc giống; {@code keyword} null/blank = không lọc text (mã hoặc tên).
     */
    List<DogResponseDto> getBreedingFemaleReadyDogs(Long breedId, String keyword);
}
