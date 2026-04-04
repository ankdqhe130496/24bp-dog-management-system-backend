package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.util.DogStatus;

import java.util.List;

public interface DogService {

    /**
     * Lấy tất cả chó.
     **/
    List<DogResponseDto> getAllDog();

    /**
     * Lấy chó theo mã chó (dogCode).
     **/
    DogResponseDto getByDogCode(String dogCode);

    /**
     * Tạo chó mới (có thể gán coupleId).
     **/
    DogResponseDto createDog(DogCreateDto dto);

    /**
     * Cập nhật thông tin chó theo dogCode.
     **/
    DogResponseDto updateDog(String dogCode, DogUpdateDto dto);

    /**
     * Cập nhật trạng thái chó (dog_status).
     **/
    DogResponseDto updateDogStatus(String dogCode, DogStatus dogStatus);

    /**
     * Gán hoặc bỏ gán cặp đôi cho chó (coupleId = null thì bỏ gán).
     **/
    DogResponseDto updateDogCouple(String dogCode, Long coupleId);

    /**
     * Lấy lịch sử trạng thái của chó.
     **/
    List<DogHistoryResponseDto> getDogHistory(String dogCode);
}
