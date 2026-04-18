package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogHistoryResponseDto {
    private Long id;
    private String dogCode;
    private Long dogStatusId;
    private String dogStatusName;
    private DogHistoryType historyType;
    private String description;
    /** Human-readable diff summary, e.g. caretaker: A -> B; unitName: X -> Y */
    private String changeSummary;
    private String name;
    private LocalDate birthDate;
    private String gender;
    private Long breedId;
    private String breedName;
    private Long coupleId;
    private String coupleDadDogCode;
    private String coupleMomDogCode;
    private String color;
    private String unitCode;
    private String unitName;
    private String birthPlace;
    private String majorCode;
    private String majorName;
    private String caretaker;
    private String breedingReadiness;
    private Boolean death;
    private String criteriaSnapshot;
    private LocalDateTime eventTime;
    private String createdBy;
    private String approveBy;
    private LocalDateTime createdDate;
    private LocalDateTime approveDate;
}
