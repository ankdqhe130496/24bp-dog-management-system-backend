package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingReadinessUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;
import vn.edu.fpt.bdbp.dogservice.mapper.DogHistoryMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.BreedRepository;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.repository.FeedingLevelRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogService;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;
import vn.edu.fpt.bdbp.dogservice.util.validator.DogStatusTransitionValidator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service xử lý nghiệp vụ quản lý chó và lịch sử trạng thái.
 */
public class DogServiceImpl implements DogService {
    private final DogRepository dogRepository;
    private final CoupleRepository coupleRepository;
    private final DogStatusRepository dogStatusRepository;
    private final BreedRepository breedRepository;
    private final DogHistoryRepository dogHistoryRepository;
    private final FeedingLevelRepository feedingLevelRepository;
    private final DogMapper dogMapper;
    private final DogHistoryMapper dogHistoryMapper;

    public DogServiceImpl(DogRepository dogRepository, CoupleRepository coupleRepository,
                          DogStatusRepository dogStatusRepository,
                          BreedRepository breedRepository,
                          DogHistoryRepository dogHistoryRepository,
                          FeedingLevelRepository feedingLevelRepository,
                          DogMapper dogMapper,
                          DogHistoryMapper dogHistoryMapper) {
        this.dogRepository = dogRepository;
        this.coupleRepository = coupleRepository;
        this.dogStatusRepository = dogStatusRepository;
        this.breedRepository = breedRepository;
        this.dogHistoryRepository = dogHistoryRepository;
        this.feedingLevelRepository = feedingLevelRepository;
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
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        return dogMapper.entityToResponseDto(dog);
    }

    /**
     * Tạo chó mới: resolve dogStatus, couple (nếu có), map DTO → entity, lưu và trả DTO.
     **/
    @Override
    public DogResponseDto createDog(DogCreateDto dto) {
        Dog existed = dogRepository.findByDogCode(dto.getDogCode());
        if (existed != null) {
            throw new BadRequestException("Mã chó đã tồn tại: " + dto.getDogCode());
        }
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó."));
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new BadRequestException("Không tìm thấy cặp đôi."))
                : null;
        FeedingLevel feedingLevel = dto.getFeedingLevelId() != null
                ? feedingLevelRepository.findById(dto.getFeedingLevelId())
                .orElseThrow(() -> new BadRequestException("Không tìm thấy mức ăn."))
                : null;
        Breed breed = resolveBreed(dto.getBreedId());

        Dog dog = dogMapper.createDtoToNewEntity(dto, status, couple, feedingLevel, breed);
        if (couple != null) {
            applyParentInfoFromCouple(dog, couple);
            dog.setParentSource(ParentSource.COUPLE_EVENT);
        } else {
            dog.setParentSource(ParentSource.MANUAL);
        }
        applyBreedingReadinessAfterCreate(dog, dto.getBreedingReadiness());
        applyAuditOnCreate(dog);
        Dog saved = dogRepository.save(dog);

        saveDogHistory(saved, saved.getDogStatus(), "Tạo mới hồ sơ chó");

        Dog forResponse = dogRepository.findByDogCode(saved.getDogCode());
        return dogMapper.entityToResponseDto(forResponse != null ? forResponse : saved);
    }

    /**
     * Cập nhật chó theo dogCode: resolve status và couple, áp dụng DTO lên entity, lưu và trả DTO.
     **/
    @Override
    public DogResponseDto updateDog(String dogCode, DogUpdateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        if (dog.isDeath()) {
            throw new BadRequestException("Chó đã báo tử, không thể cập nhật thông tin.");
        }
        DogStatus status = dogStatusRepository.findById(dto.getDogStatusId())
                .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó."));
        validateStatusOnUpdate(dog, status);
        Couple couple = dto.getCoupleId() != null
                ? coupleRepository.findById(dto.getCoupleId()).orElseThrow(() -> new BadRequestException("Không tìm thấy cặp đôi."))
                : null;
        FeedingLevel feedingLevel = dto.getFeedingLevelId() != null
                ? feedingLevelRepository.findById(dto.getFeedingLevelId())
                .orElseThrow(() -> new BadRequestException("Không tìm thấy mức ăn."))
                : null;
        Breed breed = resolveBreed(dto.getBreedId());

        boolean parentInfoLocked = hasAnyParentInfo(dog);
        String dadNameBefore = dog.getDadDogName();
        String dadCodeBefore = dog.getDadDogCode();
        Integer dadBirthYearBefore = dog.getDadDogBirthyear();
        String dadAddressBefore = dog.getDadDogAddress();
        String momNameBefore = dog.getMomDogName();
        String momCodeBefore = dog.getMomDogCode();
        Integer momBirthYearBefore = dog.getMomDogBirthyear();
        String momAddressBefore = dog.getMomDogAddress();

        dogMapper.applyUpdateDtoToEntity(dog, dto, status, couple, feedingLevel, breed);
        applyBreedingReadinessAfterUpdate(dog, dto.getBreedingReadiness());
        if (!parentInfoLocked && couple != null) {
            applyParentInfoFromCouple(dog, couple);
        }
        if (parentInfoLocked) {
            dog.setDadDogName(dadNameBefore);
            dog.setDadDogCode(dadCodeBefore);
            dog.setDadDogBirthyear(dadBirthYearBefore);
            dog.setDadDogAddress(dadAddressBefore);
            dog.setMomDogName(momNameBefore);
            dog.setMomDogCode(momCodeBefore);
            dog.setMomDogBirthyear(momBirthYearBefore);
            dog.setMomDogAddress(momAddressBefore);
        }
        syncParentSource(dog);
        applyAuditOnUpdate(dog);
        dogRepository.save(dog);
        Dog forResponse = dogRepository.findByDogCode(dogCode);
        return dogMapper.entityToResponseDto(forResponse != null ? forResponse : dog);
    }

    /**
     * Cập nhật chỉ trạng thái chó (dog_status_id).
     **/
    @Override
    public DogResponseDto updateDogStatus(String dogCode, Long statusId) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }

        if (dog.getDogStatus() != null && dog.getDogStatus().getId().equals(statusId)) {
            return dogMapper.entityToResponseDto(dog);
        }

        if (dog.isDeath()) {
            throw new BadRequestException("Không thể đổi trạng thái chó đã báo tử.");
        }

        DogStatus status = dogStatusRepository.findById(statusId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó."));
        DogStatusTransitionValidator.assertAllowedTransition(dog.getDogStatus(), status);
        dog.setDogStatus(status);
        applyBreedingReadinessAfterStatusChange(dog);
        applyAuditOnUpdate(dog);
        dogRepository.save(dog);

        saveDogHistory(dog, status, "Cập nhật trạng thái chó");

        Dog forResponse = dogRepository.findByDogCode(dogCode);
        return dogMapper.entityToResponseDto(forResponse != null ? forResponse : dog);
    }

    /**
     * Gán hoặc bỏ gán cặp đôi: coupleId != null thì resolve và set,
     * null thì set couple = null.
     **/
    @Override
    public DogResponseDto updateDogCouple(String dogCode, Long coupleId) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        if (dog.isDeath()) {
            throw new BadRequestException("Chó đã báo tử, không thể cập nhật thông tin.");
        }
        Couple couple = coupleId != null
                ? coupleRepository.findById(coupleId).orElseThrow(() -> new BadRequestException("Không tìm thấy cặp đôi."))
                : null;
        dog.setCouple(couple);
        if (couple != null) {
            applyParentInfoFromCouple(dog, couple);
            dog.setParentSource(ParentSource.COUPLE_EVENT);
        } else {
            syncParentSource(dog);
        }
        applyAuditOnUpdate(dog);
        dogRepository.save(dog);
        Dog forResponse = dogRepository.findByDogCode(dogCode);
        return dogMapper.entityToResponseDto(forResponse != null ? forResponse : dog);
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

    @Override
    public DogResponseDto updateBreedingReadiness(String dogCode, BreedingReadinessUpdateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        if (dog.isDeath()) {
            throw new BadRequestException("Chó đã báo tử, không thể cập nhật thông tin.");
        }
        if (!isEligibleBreedingFemale(dog)) {
            throw new BadRequestException("Chỉ chó cái trạng thái chó giống mới cập nhật sẵn sàng phối.");
        }
        BreedingReadinessStatus r = dto.getBreedingReadiness();
        if (r != BreedingReadinessStatus.READY && r != BreedingReadinessStatus.NOT_READY) {
            throw new BadRequestException("Chỉ được đặt Sẵn sàng phối hoặc Chưa sẵn sàng phối.");
        }
        dog.setBreedingReadiness(r);
        applyAuditOnUpdate(dog);
        dogRepository.save(dog);
        Dog forResponse = dogRepository.findByDogCode(dogCode);
        return dogMapper.entityToResponseDto(forResponse != null ? forResponse : dog);
    }

    @Override
    public List<DogResponseDto> listFemaleBreedingReadyForMale(String maleDogCode) {
        Dog male = dogRepository.findByDogCode(maleDogCode);
        if (male == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + maleDogCode);
        }
        if (male.isDeath()) {
            throw new BadRequestException("Chó đực đã báo tử.");
        }
        if (male.getGender() != Gender.MALE) {
            throw new BadRequestException("Mã chó không phải chó đực.");
        }
        if (male.getDogStatus() == null) {
            throw new BadRequestException("Thiếu trạng thái chó.");
        }
        if (DogStatusTransitionValidator.resolveWorkflowCode(male.getDogStatus()) != DogStatusCode.BREEDING) {
            throw new BadRequestException("Chó đực phải đang ở trạng thái chó giống.");
        }
        List<Dog> females = dogRepository.findFemaleBreedingReadyByStatus(
                Gender.FEMALE,
                BreedingReadinessStatus.READY,
                male.getDogStatus().getId(),
                maleDogCode
        );
        return females.stream().map(dogMapper::entityToResponseDto).collect(Collectors.toList());
    }

    @Override
    public List<String> getBreedingReadinessOptions() {
        return Arrays.stream(BreedingReadinessStatus.values())
                .map(BreedingReadinessStatus::getLabel)
                .collect(Collectors.toList());
    }

    /** Chuyển trạng thái theo workflow, không cho nhảy cóc. */
    private void validateStatusOnUpdate(Dog dog, DogStatus newStatus) {
        boolean statusChanging = dog.getDogStatus() == null
                || !dog.getDogStatus().getId().equals(newStatus.getId());

        if (statusChanging) {
            DogStatusTransitionValidator.assertAllowedTransition(dog.getDogStatus(), newStatus);
        }
    }

    private boolean isEligibleBreedingFemale(Dog dog) {
        if (dog.isDeath() || dog.getGender() != Gender.FEMALE || dog.getDogStatus() == null) {
            return false;
        }
        return DogStatusTransitionValidator.resolveWorkflowCode(dog.getDogStatus()) == DogStatusCode.BREEDING;
    }

    private void applyBreedingReadinessAfterCreate(Dog dog, BreedingReadinessStatus requested) {
        if (!isEligibleBreedingFemale(dog)) {
            if (requested == BreedingReadinessStatus.READY || requested == BreedingReadinessStatus.NOT_READY) {
                throw new BadRequestException("Chỉ chó cái chó giống còn sống mới được đặt sẵn sàng phối.");
            }
            dog.setBreedingReadiness(BreedingReadinessStatus.NOT_APPLICABLE);
            return;
        }
        if (requested == null || requested == BreedingReadinessStatus.NOT_APPLICABLE) {
            dog.setBreedingReadiness(BreedingReadinessStatus.NOT_READY);
            return;
        }
        if (requested != BreedingReadinessStatus.READY && requested != BreedingReadinessStatus.NOT_READY) {
            dog.setBreedingReadiness(BreedingReadinessStatus.NOT_READY);
            return;
        }
        dog.setBreedingReadiness(requested);
    }

    private void applyBreedingReadinessAfterUpdate(Dog dog, BreedingReadinessStatus requested) {
        if (!isEligibleBreedingFemale(dog)) {
            if (requested == BreedingReadinessStatus.READY || requested == BreedingReadinessStatus.NOT_READY) {
                throw new BadRequestException("Chỉ chó cái chó giống còn sống mới được đặt sẵn sàng phối.");
            }
            dog.setBreedingReadiness(BreedingReadinessStatus.NOT_APPLICABLE);
            return;
        }
        if (requested == BreedingReadinessStatus.NOT_APPLICABLE) {
            throw new BadRequestException("Chó cái chó giống phải dùng Sẵn sàng phối hoặc Chưa sẵn sàng phối (hoặc cập nhật riêng trường sẵn sàng phối).");
        }
        if (requested == null) {
            if (dog.getBreedingReadiness() == null
                    || dog.getBreedingReadiness() == BreedingReadinessStatus.NOT_APPLICABLE) {
                dog.setBreedingReadiness(BreedingReadinessStatus.NOT_READY);
            }
            return;
        }
        dog.setBreedingReadiness(requested);
    }

    private void applyBreedingReadinessAfterStatusChange(Dog dog) {
        if (!isEligibleBreedingFemale(dog)) {
            dog.setBreedingReadiness(BreedingReadinessStatus.NOT_APPLICABLE);
            return;
        }
        if (dog.getBreedingReadiness() == null
                || dog.getBreedingReadiness() == BreedingReadinessStatus.NOT_APPLICABLE) {
            dog.setBreedingReadiness(BreedingReadinessStatus.NOT_READY);
        }
    }

    private static void syncParentSource(Dog dog) {
        if (dog.getCouple() != null) {
            dog.setParentSource(ParentSource.COUPLE_EVENT);
            return;
        }
        dog.setParentSource(ParentSource.MANUAL);
    }

    private Breed resolveBreed(Long breedId) {
        if (breedId == null) {
            return null;
        }
        return breedRepository.findById(breedId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy giống chó."));
    }

    private void applyAuditOnCreate(Dog dog) {
        var now = DateUtil.now();
        String u = currentUsername();
        dog.setCreatedAt(now);
        dog.setCreatedBy(u);
        dog.setUpdatedAt(now);
        dog.setUpdatedBy(u);
    }

    private void applyAuditOnUpdate(Dog dog) {
        dog.setUpdatedAt(DateUtil.now());
        dog.setUpdatedBy(currentUsername());
    }

    private static boolean hasAnyParentInfo(Dog dog) {
        return hasText(dog.getDadDogName())
                || hasText(dog.getDadDogCode())
                || dog.getDadDogBirthyear() != null
                || hasText(dog.getDadDogAddress())
                || hasText(dog.getMomDogName())
                || hasText(dog.getMomDogCode())
                || dog.getMomDogBirthyear() != null
                || hasText(dog.getMomDogAddress());
    }

    private static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private static String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            return auth.getName();
        }
        return "";
    }

    private void saveDogHistory(Dog dog, DogStatus status, String note) {
        String username = currentUsername();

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
