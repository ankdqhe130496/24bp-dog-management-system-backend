package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.mapping.CoupleMapper;
import vn.edu.fpt.bdbp.dogservice.mapping.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;

import java.util.List;
import java.util.stream.Collectors;

/** Implementation của CoupleService: tạo cặp, lấy chi tiết, lấy danh sách chó con theo cặp. */
@Service
public class CoupleImpl implements CoupleService {
    private final CoupleRepository coupleRepository;
    private final DogRepository dogRepository;
    private final CoupleMapper coupleMapper;
    private final DogMapper dogMapper;

    public CoupleImpl(CoupleRepository coupleRepository, DogRepository dogRepository,
                      CoupleMapper coupleMapper, DogMapper dogMapper) {
        this.coupleRepository = coupleRepository;
        this.dogRepository = dogRepository;
        this.coupleMapper = coupleMapper;
        this.dogMapper = dogMapper;
    }

    /** Tạo cặp đôi từ DTO, lưu và trả CoupleResponseDto. */
    @Override
    public CoupleResponseDto createCouple(CoupleCreateDto dto) {
        Couple couple = coupleMapper.createDtoToNewEntity(dto);
        Couple saved = coupleRepository.save(couple);
        return coupleMapper.entityToResponseDto(saved);
    }

    /** Lấy cặp đôi theo id, throw nếu không tìm thấy. */
    @Override
    public CoupleResponseDto getByCoupleId(Long id) {
        Couple couple = coupleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
        return coupleMapper.entityToResponseDto(couple);
    }

    /** Lấy thông tin cặp đôi + danh sách chó con thuộc cặp (coupleId). */
    @Override
    public CoupleDogsResponseDto getDogsByCoupleId(Long coupleId) {
        Couple couple = coupleRepository.findById(coupleId)
                .orElseThrow(() -> new RuntimeException("Couple not found"));
        List<Dog> dogs = dogRepository.findByCouple_Id(coupleId);
        List<DogResponseDto> dogDtos = dogs.stream()
                .map(dogMapper::entityToResponseDto)
                .collect(Collectors.toList());
        return new CoupleDogsResponseDto(
                coupleMapper.entityToResponseDto(couple),
                dogDtos
        );
    }
}
