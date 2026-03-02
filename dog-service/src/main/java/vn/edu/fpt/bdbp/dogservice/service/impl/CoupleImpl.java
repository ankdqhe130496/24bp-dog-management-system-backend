package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.mapping.CoupleMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

@Service
public class CoupleImpl implements CoupleService {
    private final CoupleRepository coupleRepository;
    private final CoupleMapper coupleMapper;

    public CoupleImpl(CoupleRepository coupleRepository, CoupleMapper coupleMapper) {
        this.coupleRepository = coupleRepository;
        this.coupleMapper = coupleMapper;
    }

    @Override
    public CoupleResponseDto createCouple(CoupleCreateDto dto) {
        Couple couple = coupleMapper.createDtoToNewEntity(dto);
        Couple saved = coupleRepository.save(couple);
        return coupleMapper.entityToResponseDto(saved);
    }

    @Override
    public CoupleResponseDto getByCoupleId(Long id) {
        Couple couple = coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
        return coupleMapper.entityToResponseDto(couple);
    }
}
