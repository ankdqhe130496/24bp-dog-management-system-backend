package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogWeight;
import vn.edu.fpt.bdbp.dogservice.mapper.DogWeightMapper;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogWeightRepository;
import vn.edu.fpt.bdbp.dogservice.service.DogWeightService;

import java.util.List;
import java.util.stream.Collectors;

@Service
/**
 * Service xử lý nghiệp vụ quản lý cân nặng theo từng chó.
 */
public class DogWeightServiceImpl implements DogWeightService {
    private final DogWeightRepository dogWeightRepository;
    private final DogRepository dogRepository;
    private final DogWeightMapper dogWeightMapper;

    public DogWeightServiceImpl(DogWeightRepository dogWeightRepository,
                                DogRepository dogRepository,
                                DogWeightMapper dogWeightMapper) {
        this.dogWeightRepository = dogWeightRepository;
        this.dogRepository = dogRepository;
        this.dogWeightMapper = dogWeightMapper;
    }

    /**
     * Thêm một bản ghi cân nặng cho chó theo dogCode.
     */
    @Override
    public DogWeightResponseDto addWeight(String dogCode, DogWeightCreateDto dto) {
        Dog dog = dogRepository.findByDogCode(dogCode);
        if (dog == null) throw new RuntimeException("Dog not found");
        DogWeight entity = dogWeightMapper.createDtoToEntity(dto, dog);
        DogWeight saved = dogWeightRepository.save(entity);
        return dogWeightMapper.entityToResponseDto(saved);
    }

    /**
     * Lấy lịch sử cân nặng của chó, sắp xếp mới nhất trước.
     */
    @Override
    public List<DogWeightResponseDto> getWeightsByDogCode(String dogCode) {
        return dogWeightRepository.findByDog_DogCodeOrderByWeightDateDesc(dogCode).stream()
                .map(dogWeightMapper::entityToResponseDto)
                .collect(Collectors.toList());
    }
}
