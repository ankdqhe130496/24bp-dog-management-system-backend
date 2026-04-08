package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.FeedingLevelUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.FeedingLevel;
import vn.edu.fpt.bdbp.dogservice.mapper.FeedingLevelMapper;
import vn.edu.fpt.bdbp.dogservice.repository.FeedingLevelRepository;
import vn.edu.fpt.bdbp.dogservice.service.FeedingLevelService;

import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service xử lý nghiệp vụ CRUD cho FeedingLevel.
 */
public class FeedingLevelServiceImpl implements FeedingLevelService {

    private final FeedingLevelRepository feedingLevelRepository;
    private final FeedingLevelMapper feedingLevelMapper;

    public FeedingLevelServiceImpl(FeedingLevelRepository feedingLevelRepository,
                                   FeedingLevelMapper feedingLevelMapper) {
        this.feedingLevelRepository = feedingLevelRepository;
        this.feedingLevelMapper = feedingLevelMapper;
    }

    /**
     * Lấy toàn bộ mức ăn và map sang response DTO.
     */
    @Override
    public List<FeedingLevelResponseDto> getAll() {
        return feedingLevelRepository.findAll().stream()
                .map(feedingLevelMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Lấy chi tiết mức ăn theo id.
     */
    @Override
    public FeedingLevelResponseDto getById(Long id) {
        FeedingLevel entity = feedingLevelRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy mức ăn với id: " + id));
        return feedingLevelMapper.entityToResponseDto(entity);
    }

    /**
     * Tạo mới mức ăn.
     */
    @Override
    public FeedingLevelResponseDto create(FeedingLevelCreateDto dto) {
        FeedingLevel entity = feedingLevelMapper.createDtoToEntity(dto);
        return feedingLevelMapper.entityToResponseDto(feedingLevelRepository.save(entity));
    }

    /**
     * Cập nhật mức ăn theo id.
     */
    @Override
    public FeedingLevelResponseDto update(Long id, FeedingLevelUpdateDto dto) {
        FeedingLevel entity = feedingLevelRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy mức ăn với id: " + id));
        feedingLevelMapper.applyUpdateDtoToEntity(entity, dto);
        return feedingLevelMapper.entityToResponseDto(feedingLevelRepository.save(entity));
    }

    /**
     * Xóa mức ăn theo id.
     */
    @Override
    public void delete(Long id) {
        FeedingLevel entity = feedingLevelRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy mức ăn với id: " + id));
        feedingLevelRepository.delete(entity);
    }
}
