package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.BreedingReadinessUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.time.LocalDateTime;
import java.util.List;

public interface DogService {

    /**
     * Lấy tất cả chó.
     **/
    List<DogResponseDto> getAllDog();

    /**
     * Tìm chó theo keyword tổng quát trên nhiều trường (mã, tên, đơn vị, thông tin liên quan...).
     * Lọc giới tính: {@code gender} nhận 1 (Đực) hoặc 0 (Cái).
     * Lọc đơn vị theo select: {@code unitId}.
     * Lọc trạng thái theo select: {@code statusId}.
     */
    List<DogResponseDto> searchDogs(
            String keyword,
            Integer gender,
            Long statusId,
            Integer unitId,
            Boolean death);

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
     * Cập nhật trạng thái chó (dog_status_id).
     **/
    DogResponseDto updateDogStatus(String dogCode, DogUpdateDto dto);

    /**
     * Gán hoặc bỏ gán cặp đôi cho chó (coupleId = null thì bỏ gán).
     **/
    DogResponseDto updateDogCouple(String dogCode, Long coupleId);

    /**
     * Lấy lịch sử trạng thái của chó.
     **/
    List<DogHistoryResponseDto> getDogHistory(String dogCode);

    List<DogHistoryResponseDto> searchDogHistory(
            String dogCode,
            DogHistoryType historyType,
            LocalDateTime fromTime,
            LocalDateTime toTime,
            String keyword
    );

    /**
     * Cập nhật riêng trạng thái sẵn sàng phối (chó cái chó giống).
     **/
    DogResponseDto updateBreedingReadiness(String dogCode, BreedingReadinessUpdateDto dto);

    /**
     * Danh sách chó cái chó giống sẵn sàng phối khi đã chọn một chó đực (mã chó giống).
     **/
    List<DogResponseDto> listFemaleBreedingReadyForMale(String maleDogCode);

    /**
     * Danh sách lựa chọn sẵn sàng phối hiển thị cho UI (tiếng Việt).
     **/
    List<String> getBreedingReadinessOptions();
    void updateMajorAndStatus(String dogCode, String majorName, Long newStatusId);
}
