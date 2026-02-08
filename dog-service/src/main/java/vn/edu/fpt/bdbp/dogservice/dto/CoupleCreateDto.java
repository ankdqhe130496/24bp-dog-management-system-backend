package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CoupleCreateDto {
    private String dadDogCode;
    private String momDogCode;
    private LocalDate matingDate;
    private String status;
}
