package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;

public interface CoupleService {
    Couple createCouple(CoupleCreateDto dto);
    Couple getByCoupleId(Long id);
}
