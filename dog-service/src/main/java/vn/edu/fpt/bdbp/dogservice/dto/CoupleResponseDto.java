package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CoupleResponseDto {
    private Long id;
    private String dadDogCode;
    private String momDogCode;
    private LocalDate matingDate;
    private CoupleStatus status;
}
