package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Achievement;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.mapper.AchievementMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogHistoryMapper;
import vn.edu.fpt.bdbp.dogservice.repository.AchievementRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.AchievementService;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AchievementServiceImpl implements AchievementService {
    private final AchievementRepository achievementRepository;
    private final DogRepository dogRepository;
    private final AchievementMapper achievementMapper;
    private final DogHistoryMapper dogHistoryMapper;
    private final DogHistoryRepository dogHistoryRepository;

    public AchievementServiceImpl(
            AchievementRepository achievementRepository,
            DogRepository dogRepository,
            AchievementMapper achievementMapper,
            DogHistoryMapper dogHistoryMapper,
            DogHistoryRepository dogHistoryRepository) {
        this.achievementRepository = achievementRepository;
        this.dogRepository = dogRepository;
        this.achievementMapper = achievementMapper;
        this.dogHistoryMapper = dogHistoryMapper;
        this.dogHistoryRepository = dogHistoryRepository;
    }

    @Override
    public List<AchievementResponseDto> listByDogCode(String dogCode) {
        ensureDog(dogCode);
        return achievementRepository.findByDog_DogCodeOrderByAchievedAtDesc(dogCode)
                .stream().map(achievementMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public AchievementResponseDto create(String dogCode, AchievementCreateDto dto) {
        Dog dog = ensureDog(dogCode);
        Achievement entity = achievementMapper.toEntity(dto, dog);
        var now = DateUtil.now();
        String user = currentUsername();
        entity.setCreatedAt(now);
        entity.setCreatedBy(user);
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(user);
        Achievement saved = achievementRepository.save(entity);
        saveAchievementHistory(
                dog,
                DogHistoryType.ACHIEVEMENT_CREATE,
                "Tạo chiến công",
                String.format("achievement.title: %s -> %s", null, saved.getTitle()));
        return achievementMapper.toDto(saved);
    }

    @Override
    public AchievementResponseDto update(String dogCode, Long achievementId, AchievementUpdateDto dto) {
        Dog dog = ensureDog(dogCode);
        Achievement entity = findByIdAndDog(achievementId, dogCode);
        String oldTitle = entity.getTitle();
        achievementMapper.applyUpdate(entity, dto);
        entity.setUpdatedAt(DateUtil.now());
        entity.setUpdatedBy(currentUsername());
        Achievement saved = achievementRepository.save(entity);
        saveAchievementHistory(
                dog,
                DogHistoryType.ACHIEVEMENT_UPDATE,
                "Cập nhật chiến công",
                String.format("achievement.title: %s -> %s", oldTitle, saved.getTitle()));
        return achievementMapper.toDto(saved);
    }

    @Override
    public void delete(String dogCode, Long achievementId) {
        Dog dog = ensureDog(dogCode);
        Achievement entity = findByIdAndDog(achievementId, dogCode);
        achievementRepository.delete(entity);
        saveAchievementHistory(
                dog,
                DogHistoryType.ACHIEVEMENT_DELETE,
                "Xóa chiến công",
                String.format("achievement.title: %s -> %s", entity.getTitle(), null));
    }

    private Achievement findByIdAndDog(Long id, String dogCode) {
        Achievement entity = achievementRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy chiến công với id: " + id));
        if (entity.getDog() == null || !dogCode.equals(entity.getDog().getDogCode())) {
            throw new BadRequestException("Chiến công không thuộc chó " + dogCode);
        }
        return entity;
    }

    private Dog ensureDog(String dogCode) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        return dog;
    }

    private void saveAchievementHistory(
            Dog dog,
            DogHistoryType type,
            String description,
            String changeSummary) {
        DogHistory h = dogHistoryMapper.createHistoryEntity(
                dog,
                dog.getDogStatus(),
                type,
                description,
                changeSummary,
                DateUtil.now(),
                currentUsername()
        );
        dogHistoryRepository.save(h);
    }

    private static String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            return auth.getName();
        }
        return "";
    }
}
