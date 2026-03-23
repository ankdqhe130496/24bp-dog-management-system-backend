package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;
import vn.edu.fpt.bdbp.dogservice.repository.FeedingLevelRepository;
import vn.edu.fpt.bdbp.dogservice.service.FeedingLevelService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedingLevelServiceImpl implements FeedingLevelService {

    private final FeedingLevelRepository feedingLevelRepository;

    public FeedingLevelServiceImpl(FeedingLevelRepository feedingLevelRepository) {
        this.feedingLevelRepository = feedingLevelRepository;
    }

    @Override
    public List<FeedingLevelResponseDto> getAll() {
        return feedingLevelRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FeedingLevelResponseDto getById(Long id) {
        FeedingLevel entity = feedingLevelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feeding level not found with id: " + id));
        return toDto(entity);
    }

    @Override
    public FeedingLevelResponseDto create(FeedingLevelCreateDto dto) {
        FeedingLevel entity = new FeedingLevel();
        entity.setNameFeedingLevel(dto.getNameFeedingLevel());
        entity.setCost(dto.getCost());
        return toDto(feedingLevelRepository.save(entity));
    }

    @Override
    public FeedingLevelResponseDto update(Long id, FeedingLevelUpdateDto dto) {
        FeedingLevel entity = feedingLevelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feeding level not found with id: " + id));
        entity.setNameFeedingLevel(dto.getNameFeedingLevel());
        entity.setCost(dto.getCost());
        return toDto(feedingLevelRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        FeedingLevel entity = feedingLevelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feeding level not found with id: " + id));
        feedingLevelRepository.delete(entity);
    }

    private FeedingLevelResponseDto toDto(FeedingLevel entity) {
        return new FeedingLevelResponseDto(
                entity.getId(),
                entity.getNameFeedingLevel(),
                entity.getCost()
        );
    }
}
