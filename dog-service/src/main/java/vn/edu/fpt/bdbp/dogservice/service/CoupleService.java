package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;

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
}
