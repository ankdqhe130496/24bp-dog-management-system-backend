package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class VisitResponse {

    private Integer id;

    private Integer medicalRecordId;

    private LocalDate visitDate;

    private String veterinarianName;

    private String diseaseName;

    private String symptoms;

    private String note;

    private LocalDateTime createdAt;
}
