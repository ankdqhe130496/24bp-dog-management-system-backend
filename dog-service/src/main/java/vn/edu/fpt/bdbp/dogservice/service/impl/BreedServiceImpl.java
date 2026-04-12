package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.BreedCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.BreedUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;
import vn.edu.fpt.bdbp.dogservice.mapper.BreedMapper;
import vn.edu.fpt.bdbp.dogservice.repository.BreedRepository;
import vn.edu.fpt.bdbp.dogservice.service.BreedService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BreedServiceImpl implements BreedService {

    private final BreedRepository breedRepository;
    private final BreedMapper breedMapper;

    public BreedServiceImpl(BreedRepository breedRepository, BreedMapper breedMapper) {
        this.breedRepository = breedRepository;
        this.breedMapper = breedMapper;
    }

    @Override
    public List<BreedResponseDto> getAll() {
        return breedRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream()
                .map(breedMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public BreedResponseDto getById(Long id) {
        Breed entity = breedRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy giống chó với id: " + id));
        return breedMapper.entityToResponseDto(entity);
    }

    @Override
    public BreedResponseDto create(BreedCreateDto dto) {
        Breed entity = breedMapper.createDtoToEntity(dto);
        var now = DateUtil.now();
        String user = currentUsername();
        entity.setCreatedAt(now);
        entity.setCreatedBy(user);
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(user);
        return breedMapper.entityToResponseDto(breedRepository.save(entity));
    }

    @Override
    public BreedResponseDto update(Long id, BreedUpdateDto dto) {
        Breed entity = breedRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy giống chó với id: " + id));
        breedMapper.applyUpdateDtoToEntity(entity, dto);
        entity.setUpdatedAt(DateUtil.now());
        entity.setUpdatedBy(currentUsername());
        return breedMapper.entityToResponseDto(breedRepository.save(entity));
    }

    private static String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            return auth.getName();
        }
        return "";
    }

    @Override
    public void delete(Long id) {
        Breed entity = breedRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy giống chó với id: " + id));
        try {
            breedRepository.delete(entity);
        } catch (DataIntegrityViolationException e) {
            throw new BadRequestException("Không xóa được giống chó: vẫn đang được chó tham chiếu (id: " + id + ").", e);
        }
    }
}
