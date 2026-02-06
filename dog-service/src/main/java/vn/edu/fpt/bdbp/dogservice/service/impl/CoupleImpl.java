package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

@Service
public class CoupleImpl implements CoupleService {
    private final CoupleRepository coupleRepository;

    public CoupleImpl(CoupleRepository coupleRepository){
        this.coupleRepository = coupleRepository;
    }
    @Override
    public Couple createCouple(CoupleCreateDto dto) {
        Couple couple = new Couple();
        couple.setDadDogCode(dto.getDadDogCode());
        couple.setMomDogCode(dto.getMomDogCode());
        couple.setMatingDate(dto.getMatingDate());
        couple.setStatus(dto.getStatus());
        return coupleRepository.save(couple);
    }

    @Override
    public Couple getByCoupleId(Long id) {
        return coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
    }
}
