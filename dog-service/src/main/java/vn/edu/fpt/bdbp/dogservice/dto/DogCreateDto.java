package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

import java.time.LocalDate;

@Getter
@Setter
public class DogCreateDto {
    @NotBlank
    private String name;
    private LocalDate birthDate;

    @NotBlank
    private String dogCode;

    @NotNull
    private Gender gender;

    @NotNull
    private Long dogStatusId;

    private Long coupleId;
    /** FK 24dp_dms_breed; có thể null. */
    private Long breedId;
    private String color;

    @NotBlank
    private String unitCode;

    /** Tùy chọn: id đơn vị từ select (lưu để lọc theo unitId). */
    private Integer unitId;

    @NotBlank
    private String unitName;
    private String birthPlace;
    private String majorCode;
    private String majorName;
    private String caretaker;

    private String dadDogName;
    private String dadDogCode;
    private Integer dadDogBirthyear;
    private String dadDogAddress;

    private String momDogName;
    private String momDogCode;
    private Integer momDogBirthyear;
    private String momDogAddress;

    /** Nếu bỏ qua thì mặc định false (còn sống). */
    private Boolean death;

    /**
     * Chỉ áp dụng cho chó cái trạng thái chó giống; bỏ qua thì hệ thống gán mặc định (Chưa sẵn sàng phối).
     */
    private BreedingReadinessStatus breedingReadiness;
}
