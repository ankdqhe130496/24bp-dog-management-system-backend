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
     * Tìm chó: {@code keyword} / {@code q} / {@code dogCode} gộp thành một chuỗi tìm (ưu tiên theo thứ tự đó).
     * Lọc trạng thái: {@code statusId} hoặc {@code dogStatus} (id, mã enum DogStatusCode, hoặc nhãn tiếng Việt trong DB).
     */
    List<DogResponseDto> searchDogs(
            String keyword,
            String dogCode,
            String q,
            Long statusId,
            String dogStatus,
            Long breedId,
            String unitCode,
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
}
