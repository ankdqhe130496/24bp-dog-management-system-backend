package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class DogUpdateDto {
    @NotBlank
    private String name;
    private LocalDate birthDate;

    @NotNull
    private Gender gender;

    @NotNull
    private Long dogStatusId;

    private Long coupleId;
    private Long breedId;
    private String color;

    private String unitCode;
    private Integer unitId;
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

    /** Bắt buộc trên PUT: gửi JSON boolean {@code true}/{@code false} (key {@code death}). */
    @NotNull
    private Boolean death;

    /**
     * Gửi null nếu không đổi; chỉ hợp lệ khi chó cái + chó giống + còn sống (READY / Chưa sẵn sàng).
     */
    private BreedingReadinessStatus breedingReadiness;

    /** Optional business event time, mainly used for status/history logging. */
    private LocalDateTime eventTime;
}
