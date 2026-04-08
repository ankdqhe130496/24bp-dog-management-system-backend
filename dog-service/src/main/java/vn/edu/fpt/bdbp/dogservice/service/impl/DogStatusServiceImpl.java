package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.dao.DataIntegrityViolationException;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogStatusUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.mapper.DogStatusMapper;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogStatusService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DogStatusServiceImpl implements DogStatusService {

    private final DogStatusRepository dogStatusRepository;
    private final DogStatusMapper dogStatusMapper;

    public DogStatusServiceImpl(DogStatusRepository dogStatusRepository, DogStatusMapper dogStatusMapper) {
        this.dogStatusRepository = dogStatusRepository;
        this.dogStatusMapper = dogStatusMapper;
    }

    @Override
    public List<DogStatusResponseDto> getAll() {
        return dogStatusRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream()
                .map(dogStatusMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public DogStatusResponseDto getById(Long id) {
        DogStatus entity = dogStatusRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó với id: " + id));
        return dogStatusMapper.entityToResponseDto(entity);
    }

    @Override
    public DogStatusResponseDto create(DogStatusCreateDto dto) {
        DogStatus entity = dogStatusMapper.createDtoToEntity(dto);
        return dogStatusMapper.entityToResponseDto(dogStatusRepository.save(entity));
    }

    @Override
    public DogStatusResponseDto update(Long id, DogStatusUpdateDto dto) {
        DogStatus entity = dogStatusRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó với id: " + id));
        dogStatusMapper.applyUpdateDtoToEntity(entity, dto);
        return dogStatusMapper.entityToResponseDto(dogStatusRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        DogStatus entity = dogStatusRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy trạng thái chó với id: " + id));
        try {
            dogStatusRepository.delete(entity);
        } catch (DataIntegrityViolationException e) {
            throw new BadRequestException(
                    "Không xóa được trạng thái chó: vẫn đang được chó hoặc lịch sử tham chiếu (id: " + id + ").", e);
        }
    }
}
