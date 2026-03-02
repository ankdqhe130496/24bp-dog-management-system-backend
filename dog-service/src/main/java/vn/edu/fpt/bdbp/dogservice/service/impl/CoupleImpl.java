package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

@Service
public class CoupleImpl implements CoupleService {
    private final CoupleRepository coupleRepository;

    public CoupleImpl(CoupleRepository coupleRepository) {
        this.coupleRepository = coupleRepository;
    }

    @Override
    public CoupleResponseDto createCouple(CoupleCreateDto dto) {
        Couple couple = new Couple();
        couple.setDadDogCode(dto.getDadDogCode());
        couple.setMomDogCode(dto.getMomDogCode());
        couple.setMatingDate(dto.getMatingDate());
        couple.setStatus(dto.getStatus());
        Couple saved = coupleRepository.save(couple);
        return toResponseDto(saved);
    }

    @Override
    public CoupleResponseDto getByCoupleId(Long id) {
        Couple couple = coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
        return toResponseDto(couple);
    }

    private static CoupleResponseDto toResponseDto(Couple couple) {
        return new CoupleResponseDto(
                couple.getId(),
                couple.getDadDogCode(),
                couple.getMomDogCode(),
                couple.getMatingDate(),
                couple.getStatus()
        );
    }
}
