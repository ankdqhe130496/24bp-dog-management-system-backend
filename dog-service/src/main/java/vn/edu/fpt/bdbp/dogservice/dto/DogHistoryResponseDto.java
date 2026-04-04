package vn.edu.fpt.bdbp.dogservice.dto;

import vn.edu.fpt.bdbp.dogservice.util.DogStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogHistoryResponseDto {
    private Long id;
    private String dogCode;
    private DogStatus dogStatus;
    private String note;
    private String createdBy;
    private String approveBy;
    private LocalDateTime createdDate;
    private LocalDateTime approveDate;
}
