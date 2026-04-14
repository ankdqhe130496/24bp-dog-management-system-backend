package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.AchievementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.AchievementUpdateDto;

import java.util.List;

public interface AchievementService {
    List<AchievementResponseDto> listByDogCode(String dogCode);
    AchievementResponseDto create(String dogCode, AchievementCreateDto dto);
    AchievementResponseDto update(String dogCode, Long achievementId, AchievementUpdateDto dto);
    void delete(String dogCode, Long achievementId);
}
