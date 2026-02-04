package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MedicalRecordResponse {

    private Long id;
    private String medicalRecordCode;
    private LocalDate date;
    private String dogCode;
    private String veterinarian;
    private String diagnosis;
}
