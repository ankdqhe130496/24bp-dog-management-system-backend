package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatusCode;
import vn.edu.fpt.bdbp.dogservice.entity.Gender;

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
    private Long dogStatusId;
    private Long breedingStatusId;
    private BreedingStatusCode breedingStatusCode;
    private String breedingStatusName;
    private Long coupleId;
    private Long feedingLevelId;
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
