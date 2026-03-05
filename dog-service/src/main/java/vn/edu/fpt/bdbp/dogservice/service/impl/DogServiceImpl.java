package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.mapping.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.util.List;
import java.util.stream.Collectors;

/** Implementation của DogService: CRUD chó, map entity ↔ DTO qua DogMapper. */
@Service
public class DogServiceImpl implements DogService {
    private final DogRepository dogRepository;
    private final CoupleRepository coupleRepository;
    private final DogStatusRepository dogStatusRepository;
    private final DogMapper dogMapper;

    public DogServiceImpl(DogRepository dogRepository, CoupleRepository coupleRepository,
                          DogStatusRepository dogStatusRepository, DogMapper dogMapper) {
        this.dogRepository = dogRepository;
        this.coupleRepository = coupleRepository;
        this.dogStatusRepository = dogStatusRepository;
        this.dogMapper = dogMapper;
    }

    /** Lấy tất cả chó, map sang DogResponseDto. */
    @Override
    public List<DogResponseDto> getAllDog() {
        return dogRepository.findAll().stream()
                .map(dogMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /** Lấy chó theo id, throw nếu không tìm thấy. */
    @Override
    public DogResponseDto getByDogId(Long id) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));
        return dogMapper.entityToResponseDto(dog);
    }

    /** Lấy chó theo dogCode, throw nếu không tìm thấy. */
    @Override
    public DogResponseDto getByDogCode(String dogCode) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }
        return dogMapper.entityToResponseDto(dog);
    }

    /** Tạo chó mới: resolve dogStatus và couple (nếu coupleId có), map DTO → entity, lưu và trả DTO. */
    @Override
    public DogResponseDto createDog(DogCreateDto dto) {
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;

        Dog dog = dogMapper.createDtoToNewEntity(dto, status, couple);
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }

    /** Cập nhật chó: resolve status và couple, áp dụng DTO lên entity, lưu và trả DTO. */
    @Override
    public DogResponseDto updateDog(Long id, DogUpdateDto dto) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;

        dogMapper.applyUpdateDtoToEntity(dog, dto, status, couple);
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }

    /** Cập nhật chỉ trạng thái chó (dog_status_id). */
    @Override
    public DogResponseDto updateDogStatus(Long dogId, Long statusId) {
        Dog dog = dogRepository.findById(dogId).orElseThrow(() -> new RuntimeException("Dog not found"));
        DogStatus status = dogStatusRepository.findById(statusId)
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        dog.setDogStatus(status);
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }

    /** Gán hoặc bỏ gán cặp đôi: coupleId != null thì resolve và set, null thì set couple = null. */
    @Override
    public DogResponseDto updateDogCouple(Long dogId, Long coupleId) {
        Dog dog = dogRepository.findById(dogId).orElseThrow(() -> new RuntimeException("Dog not found"));
        Couple couple = coupleId != null
                ? coupleRepository.findById(coupleId).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;
        dog.setCouple(couple);
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }
}
