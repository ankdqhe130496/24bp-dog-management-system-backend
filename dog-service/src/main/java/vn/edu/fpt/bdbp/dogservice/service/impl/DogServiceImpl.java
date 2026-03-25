package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatus;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;
import vn.edu.fpt.bdbp.dogservice.mapper.DogHistoryMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.repository.FeedingLevelRepository;
import vn.edu.fpt.bdbp.dogservice.repository.BreedingStatusRepository;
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
    private final BreedingStatusRepository breedingStatusRepository;
    private final DogMapper dogMapper;
    private final DogHistoryMapper dogHistoryMapper;

    public DogServiceImpl(DogRepository dogRepository, CoupleRepository coupleRepository,
                          DogStatusRepository dogStatusRepository,
                          DogHistoryRepository dogHistoryRepository,
                          FeedingLevelRepository feedingLevelRepository,
                          BreedingStatusRepository breedingStatusRepository,
                          DogMapper dogMapper,
                          DogHistoryMapper dogHistoryMapper) {
        this.dogRepository = dogRepository;
        this.coupleRepository = coupleRepository;
        this.dogStatusRepository = dogStatusRepository;
        this.dogHistoryRepository = dogHistoryRepository;
        this.feedingLevelRepository = feedingLevelRepository;
        this.breedingStatusRepository = breedingStatusRepository;
        this.dogMapper = dogMapper;
        this.dogHistoryMapper = dogHistoryMapper;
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
        BreedingStatus breedingStatus = breedingStatusRepository.findById(dto.getBreedingStatusId())
                .orElseThrow(() -> new RuntimeException("Breeding status not found"));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;
        FeedingLevel feedingLevel = dto.getFeedingLevelId() != null
                ? feedingLevelRepository.findById(dto.getFeedingLevelId())
                .orElseThrow(() -> new RuntimeException("Feeding level not found"))
                : null;

        Dog dog = dogMapper.createDtoToNewEntity(dto, status, breedingStatus, couple, feedingLevel);
        if (couple != null) {
            applyParentInfoFromCouple(dog, couple);
        }
        Dog saved = dogRepository.save(dog);

        // Lưu lịch sử
        saveDogHistory(saved, status, "Tạo mới hồ sơ chó");

        return dogMapper.entityToResponseDto(saved);
    }

    /**
     * Cập nhật chó theo dogCode: resolve status và couple, áp dụng DTO lên entity, lưu và trả DTO.
     **/
    @Override
    public DogResponseDto updateDog(String dogCode, DogUpdateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new RuntimeException("Dog status not found"));
        BreedingStatus breedingStatus = breedingStatusRepository.findById(dto.getBreedingStatusId())
                .orElseThrow(() -> new RuntimeException("Breeding status not found"));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;
        FeedingLevel feedingLevel = dto.getFeedingLevelId() != null
                ? feedingLevelRepository.findById(dto.getFeedingLevelId())
                .orElseThrow(() -> new RuntimeException("Feeding level not found"))
                : null;

        dogMapper.applyUpdateDtoToEntity(dog, dto, status, breedingStatus, couple, feedingLevel);
        if (couple != null) {
            applyParentInfoFromCouple(dog, couple);
        }
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }

    /**
     * Cập nhật chỉ trạng thái chó (dog_status_id).
     **/
    @Override
    public DogResponseDto updateDogStatus(String dogCode, Long statusId) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }
        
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
    public DogResponseDto updateDogCouple(String dogCode, Long coupleId) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new RuntimeException("Dog not found");
        }
        Couple couple = coupleId != null
                ? coupleRepository.findById(coupleId).orElseThrow(() -> new RuntimeException("Couple not found"))
                : null;
        dog.setCouple(couple);
        Dog saved = dogRepository.save(dog);
        return dogMapper.entityToResponseDto(saved);
    }

    /**
     * Hàm lấy lịch sử của chó thông qua dogCode.
     **/
    @Override
    public List<DogHistoryResponseDto> getDogHistory(String dogCode) {
        return dogHistoryRepository.findByDog_DogCodeOrderByCreatedDateDesc(dogCode).stream()
                .map(dogHistoryMapper::entityToResponseDto)
                .collect(Collectors.toList());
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

        DogHistory history = dogHistoryMapper.createHistoryEntity(dog, status, note, username);
        dogHistoryRepository.save(history);
    }

    /**
     * Khi có coupleId, tự động điền thông tin bố/mẹ để giảm nhập tay ở FE.
     */
    private void applyParentInfoFromCouple(Dog targetDog, Couple couple) {
        targetDog.setDadDogCode(couple.getDadDogCode());
        targetDog.setMomDogCode(couple.getMomDogCode());

        Dog dadDog = couple.getDadDogCode() != null ? dogRepository.findByDogCode(couple.getDadDogCode()) : null;
        if (dadDog != null) {
            targetDog.setDadDogName(dadDog.getName());
            targetDog.setDadDogBirthyear(dadDog.getBirthDate() != null ? dadDog.getBirthDate().getYear() : null);
        }

        Dog momDog = couple.getMomDogCode() != null ? dogRepository.findByDogCode(couple.getMomDogCode()) : null;
        if (momDog != null) {
            targetDog.setMomDogName(momDog.getName());
            targetDog.setMomDogBirthyear(momDog.getBirthDate() != null ? momDog.getBirthDate().getYear() : null);
        }
    }
}
