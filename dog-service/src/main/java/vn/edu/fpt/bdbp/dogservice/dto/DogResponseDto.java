package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.CoupleStatus;
import vn.edu.fpt.bdbp.dogservice.util.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.Gender;

import java.time.LocalDate;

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
    private DogStatus dogStatus;
    private Long coupleId;
    /** Mã bố/mẹ và ngày phối từ bảng couple (khi có couple_id). */
    private String coupleDadDogCode;
    private String coupleMomDogCode;
    private LocalDate coupleMatingDate;
    private CoupleStatus coupleStatus;
    /** Tên mức ăn từ bảng feeding_level (thay cho chỉ trả id). */
    private String feedingLevelName;
    private String unitCode;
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
    private boolean death;
}
