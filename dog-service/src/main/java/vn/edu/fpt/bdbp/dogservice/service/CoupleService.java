package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;

public interface CoupleService {
    CoupleResponseDto createCouple(CoupleCreateDto dto);
    CoupleResponseDto getByCoupleId(Long id);
}
