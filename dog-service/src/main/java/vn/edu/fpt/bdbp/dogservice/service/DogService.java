package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;

import java.util.List;

/**
 * Service nghiệp vụ chó: CRUD, tra cứu theo id/code, cập nhật trạng thái.
 */
public interface DogService {

    /** Lấy tất cả chó. */
    List<DogResponseDto> getAllDog();

    /** Lấy chó theo id. */
    DogResponseDto getByDogId(Long id);

    /** Lấy chó theo mã chó (dogCode). */
    DogResponseDto getByDogCode(String dogCode);

    /** Tạo chó mới (có thể gán coupleId). */
    DogResponseDto createDog(DogCreateDto dto);

    /** Cập nhật thông tin chó. */
    DogResponseDto updateDog(Long id, DogUpdateDto dto);

    /** Cập nhật trạng thái chó (đổi dog_status_id). */
    DogResponseDto updateDogStatus(Long dogId, Long statusId);

    /** Gán hoặc bỏ gán cặp đôi cho chó (coupleId = null thì bỏ gán). */
    DogResponseDto updateDogCouple(Long dogId, Long coupleId);
}
