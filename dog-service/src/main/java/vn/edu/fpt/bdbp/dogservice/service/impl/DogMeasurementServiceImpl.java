package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogMeasurement;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMeasurementMapper;
import vn.edu.fpt.bdbp.dogservice.repository.DogMeasurementRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogMeasurementService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DogMeasurementServiceImpl implements DogMeasurementService {

    private final DogMeasurementRepository dogMeasurementRepository;
    private final DogRepository dogRepository;
    private final DogMeasurementMapper dogMeasurementMapper;

    public DogMeasurementServiceImpl(
            DogMeasurementRepository dogMeasurementRepository,
            DogRepository dogRepository,
            DogMeasurementMapper dogMeasurementMapper) {
        this.dogMeasurementRepository = dogMeasurementRepository;
        this.dogRepository = dogRepository;
        this.dogMeasurementMapper = dogMeasurementMapper;
    }

    @Override
    public DogMeasurementResponseDto addMeasurement(String dogCode, DogMeasurementCreateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) {
            throw new BadRequestException("Không tìm thấy chó với mã: " + dogCode);
        }
        DogMeasurement entity = dogMeasurementMapper.createDtoToEntity(dto, dog);
        var measuredAt = dto.getMeasuredAt() != null ? dto.getMeasuredAt() : DateUtil.now();
        entity.setMeasuredAt(measuredAt);

        var now = DateUtil.now();
        String user = currentUsername();
        entity.setCreatedAt(now);
        entity.setCreatedBy(user);
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(user);
        DogMeasurement saved = dogMeasurementRepository.save(entity);
        return dogMeasurementMapper.entityToResponseDto(saved);
    }

    @Override
    public List<DogMeasurementResponseDto> getMeasurementsByDogCode(String dogCode) {
        return dogMeasurementRepository.findByDog_DogCodeOrderByMeasuredAtDesc(dogCode).stream()
                .map(dogMeasurementMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }

    private static String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            return auth.getName();
        }
        return "";
    }
}
