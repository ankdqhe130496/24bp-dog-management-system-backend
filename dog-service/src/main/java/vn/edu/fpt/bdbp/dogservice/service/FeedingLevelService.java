package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelUpdateDto;

import java.util.List;

public interface FeedingLevelService {

    List<FeedingLevelResponseDto> getAll();

    FeedingLevelResponseDto getById(Long id);

    FeedingLevelResponseDto create(FeedingLevelCreateDto dto);

    FeedingLevelResponseDto update(Long id, FeedingLevelUpdateDto dto);

    void delete(Long id);
}
