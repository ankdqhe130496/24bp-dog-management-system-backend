package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.repository.FeedingLevelRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DogServiceImpl implements DogService {
    private final DogRepository dogRepository;
    private final CoupleRepository coupleRepository;
    private final DogStatusRepository dogStatusRepository;
    private final DogHistoryRepository dogHistoryRepository;
    private final FeedingLevelRepository feedingLevelRepository;
    private final DogMapper dogMapper;

    public DogServiceImpl(DogRepository dogRepository, CoupleRepository coupleRepository,
                          DogStatusRepository dogStatusRepository,
                          DogHistoryRepository dogHistoryRepository,
                          FeedingLevelRepository feedingLevelRepository,
                          DogMapper dogMapper) {
        this.dogRepository = dogRepository;
        this.coupleRepository = coupleRepository;
        this.dogStatusRepository = dogStatusRepository;
        this.dogHistoryRepository = dogHistoryRepository;
        this.feedingLevelRepository = feedingLevelRepository;
        this.dogMapper = dogMapper;
    }

    /**
     * Lấy tất cả chó, map sang DogResponseDto.
     **/
    @Override
    public List<DogResponseDto> getAllDog() {
        return dogRepository.findAll().stream()
                .map(dogMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Lấy chó theo id
     **/
    @Override
    public DogResponseDto getByDogId(Long id) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));
        return dogMapper.entityToResponseDto(dog);
    }

    /**
     * Lấy chó theo dogCode
     **/
    @Override
    public DogResponseDto getByDogCode(String dogCode) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }
        return dogMapper.entityToResponseDto(dog);
    }

    /**
     * Tạo chó mới: resolve dogStatus và couple (nếu coupleId có), map DTO → entity, lưu và trả DTO.
     **/
    @Override
    public DogResponseDto createDog(DogCreateDto dto) {
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;
        FeedingLevel feedingLevel = dto.getFeedingLevelId() != null
                ? feedingLevelRepository.findById(dto.getFeedingLevelId())
                .orElseThrow(() -> new RuntimeException("Feeding level not found"))
                : null;

        Dog dog = dogMapper.createDtoToNewEntity(dto, status, couple, feedingLevel);
        Dog saved = dogRepository.save(dog);

        // Lưu lịch sử
        saveDogHistory(saved, status, "Tạo mới hồ sơ chó");

        return dogMapper.entityToResponseDto(saved);
    }

    /**
     * Cập nhật chó: resolve status và couple, áp dụng DTO lên entity, lưu và trả DTO.
     **/
    @Override
    public DogResponseDto updateDog(Long id, DogUpdateDto dto) {
        Dog dog = dogRepository.findById(id).orElseThrow(() -> new RuntimeException("Dog not found"));
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;
        FeedingLevel feedingLevel = dto.getFeedingLevelId() != null
                ? feedingLevelRepository.findById(dto.getFeedingLevelId())
                .orElseThrow(() -> new RuntimeException("Feeding level not found"))
                : null;

        dogMapper.applyUpdateDtoToEntity(dog, dto, status, couple, feedingLevel);
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }

    /**
     * Cập nhật chỉ trạng thái chó (dog_status_id).
     **/
    @Override
    public DogResponseDto updateDogStatus(Long dogId, Long statusId) {
        Dog dog = dogRepository.findById(dogId).orElseThrow(() -> new RuntimeException("Dog not found"));
        
        if (dog.getDogStatus() != null && dog.getDogStatus().getId().equals(statusId)) {
            return dogMapper.entityToResponseDto(dog); // Trạng thái không đổi
        }
        
        DogStatus status = dogStatusRepository.findById(statusId)
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        dog.setDogStatus(status);
        Dog saved = dogRepository.save(dog);

        /**
         *  Lưu lịch sử sau khi update dog
         **/
        saveDogHistory(saved, status, "Cập nhật trạng thái chó");

        return dogMapper.entityToResponseDto(saved);
    }

    /**
     * Gán hoặc bỏ gán cặp đôi: coupleId != null thì resolve và set,
     * null thì set couple = null.
     **/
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

    /**
     * Hàm lấy lịch sử của chó thông qua ID của con chó, (mới viết thêm chưa test)
     **/
    @Override
    public List<DogHistoryResponseDto> getDogHistory(Long dogId) {
        return dogHistoryRepository.findByDog_IdOrderByCreatedDateDesc(dogId).stream()
                .map(h -> new DogHistoryResponseDto(
                        h.getId(),
                        h.getDog() != null ? h.getDog().getDogCode() : null,
                        h.getDogStatus() != null ? h.getDogStatus().getId() : null,
                        h.getNote(),
                        h.getCreatedBy(),
                        h.getApproveBy(),
                        h.getCreatedDate(),
                        h.getApproveDate()
                )).collect(Collectors.toList());
    }

    /**
     * Hàm lưu lịch sử thay đổi của chó, (mới viết thêm chưa test)
     **/
    private void saveDogHistory(Dog dog, DogStatus status, String note) {
        String username = "";
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            username = auth.getName();
        }

        DogHistory history = new DogHistory();
        history.setDog(dog);
        history.setDogStatus(status);
        history.setNote(note);
        history.setCreatedBy(username);
        history.setCreatedDate(LocalDateTime.now());

        history.setApproveBy(null);
        history.setApproveDate(null);

        dogHistoryRepository.save(history);
    }
}
