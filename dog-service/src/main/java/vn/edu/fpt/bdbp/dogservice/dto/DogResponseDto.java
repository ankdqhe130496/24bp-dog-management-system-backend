package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogResponseDto {
    private Long id;
    private String name;
    private String dogCode;
    private Gender gender;
    private LocalDate birthDate;
    /** FK + tên từ bảng 24dp_dms_dog_status */
    private Long dogStatusId;
    private String dogStatusName;
    private Long coupleId;
    /** Mã bố/mẹ và ngày phối từ bảng couple (khi có couple_id). */
    private String coupleDadDogCode;
    private String coupleMomDogCode;
    private LocalDate coupleMatingDate;
    private CoupleStatus coupleStatus;
    /** Tên kế hoạch ăn hiện hành (resolve từ FeedingPlan; field giữ tên cũ cho FE). */
    private String feedingLevelName;
    private Long breedId;
    private String breedName;
    private String color;
    private LocalDateTime createdAt;
    private String createdBy;
    private LocalDateTime updatedAt;
    private String updatedBy;
    private String unitCode;
    /** Khớp id đơn vị master (unit-service) khi có lưu. */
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
    private ParentSource parentSource;
    /** Sẵn sàng phối (chó cái chó giống); các trường hợp khác là Không áp dụng. */
    private BreedingReadinessStatus breedingReadiness;
    private boolean death;
}
