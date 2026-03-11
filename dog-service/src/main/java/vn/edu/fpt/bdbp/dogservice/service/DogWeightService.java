package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogWeightCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogWeightResponseDto;

import java.util.List;

/**
 * Service cân nặng chó: thêm bản ghi cân, lấy lịch sử cân theo chó.
 */
public interface DogWeightService {

    /** Thêm một lần cân cho chó (dogCode). */
    DogWeightResponseDto addWeight(String dogCode, DogWeightCreateDto dto);

    /** Lấy danh sách cân nặng của chó theo dogCode, mới nhất trước. */
    List<DogWeightResponseDto> getWeightsByDogCode(String dogCode);
}
