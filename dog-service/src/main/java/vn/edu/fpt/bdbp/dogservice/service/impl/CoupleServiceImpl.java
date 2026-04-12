package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.mapper.CoupleMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.CoupleService;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;
import vn.edu.fpt.bdbp.dogservice.util.validator.CoupleStatusTransitionValidator;

import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service xử lý nghiệp vụ quản lý cặp đôi phối giống.
 */
public class CoupleServiceImpl implements CoupleService {
    private final CoupleRepository coupleRepository;
    private final DogRepository dogRepository;
    private final CoupleMapper coupleMapper;
    private final DogMapper dogMapper;

    public CoupleServiceImpl(CoupleRepository coupleRepository, DogRepository dogRepository,
                             CoupleMapper coupleMapper, DogMapper dogMapper) {
        this.coupleRepository = coupleRepository;
        this.dogRepository = dogRepository;
        this.coupleMapper = coupleMapper;
        this.dogMapper = dogMapper;
    }

    /**
     * Tạo cặp đôi từ DTO, lưu và trả CoupleResponseDto.
     **/
    @Override
    public CoupleResponseDto createCouple(CoupleCreateDto dto) {
        Dog dad = dogRepository.findByDogCode(dto.getDadDogCode());
        if (dad == null) {
            throw new BadRequestException("Không tìm thấy chó đực theo mã: " + dto.getDadDogCode());
        }
        Dog mom = dogRepository.findByDogCode(dto.getMomDogCode());
        if (mom == null) {
            throw new BadRequestException("Không tìm thấy chó cái theo mã: " + dto.getMomDogCode());
        }
        if (dad.isDeath()) {
            throw new BadRequestException("Chó bố đã báo tử, không thể tạo cặp.");
        }
        if (mom.isDeath()) {
            throw new BadRequestException("Chó mẹ đã báo tử, không thể tạo cặp.");
        }
        if (dad.getGender() != Gender.MALE) {
            throw new BadRequestException("Mã chó bố không phải giới tính đực.");
        }
        if (mom.getGender() != Gender.FEMALE) {
            throw new BadRequestException("Mã chó mẹ không phải giới tính cái.");
        }
        Couple couple = coupleMapper.createDtoToNewEntity(dto);
        Couple saved = coupleRepository.save(couple);
        return coupleMapper.entityToResponseDto(saved);
    }

    /**
     * Lấy cặp đôi theo id
     **/
    @Override
    public CoupleResponseDto getByCoupleId(Long id) {
        Couple couple = coupleRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy cặp đôi."));
        return coupleMapper.entityToResponseDto(couple);
    }

    /**
     * Lấy danh sách tất cả cặp đôi.
     */
    @Override
    public List<CoupleResponseDto> getAllCouples() {
        return coupleRepository.findAll().stream()
                .map(coupleMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Lấy thông tin cặp đôi + danh sách chó con thuộc cặp (coupleId).
     **/
    @Override
    public CoupleDogsResponseDto getDogsByCoupleId(Long coupleId) {
        Couple couple = coupleRepository.findById(coupleId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy cặp đôi."));
        List<Dog> dogs = dogRepository.findChildrenByCoupleReference(
                coupleId,
                ParentSource.COUPLE_EVENT,
                couple.getDadDogCode(),
                couple.getMomDogCode()
        );
        List<DogResponseDto> dogDtos = dogs.stream()
                .map(dog -> dogMapper.entityToResponseDto(dog))
                .collect(Collectors.toList());
        return coupleMapper.entityAndDogsToResponseDto(couple, dogDtos);
    }

    @Override
    public CoupleResponseDto updateCoupleStatus(Long coupleId, CoupleStatus newStatus) {
        Couple couple = coupleRepository.findById(coupleId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy cặp đôi."));
        if (newStatus == null) {
            throw new BadRequestException("Trạng thái cặp đôi mới không được để trống.");
        }
        CoupleStatus currentStatus = couple.getStatus();
        if (currentStatus == null) {
            throw new BadRequestException("Trạng thái cặp đôi hiện tại không hợp lệ.");
        }
        CoupleStatusTransitionValidator.assertAllowedTransition(currentStatus, newStatus);
        couple.setStatus(newStatus);
        Couple saved = coupleRepository.save(couple);
        return coupleMapper.entityToResponseDto(saved);
    }
}
