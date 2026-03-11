package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitResponse {

    private Integer id;

    private Integer medicalRecordId;

    private LocalDate visitDate;

    private String veterinarianName;

    private String diseaseName;

    private String symptoms;

    private String note;

    private LocalDateTime createdAt;

    // Quan trọng: Danh sách thuốc kê trong lần khám này để hiện ở FE
    private List<PrescriptionRecordResponse> prescriptions;
}