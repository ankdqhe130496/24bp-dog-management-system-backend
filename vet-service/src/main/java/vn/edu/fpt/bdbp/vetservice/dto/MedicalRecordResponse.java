package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;
import java.time.LocalDate;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Data
public class MedicalRecordResponse {

    private Long id;
    private String code;
    private LocalDate date;
    private String dogCode;
    private String veterinarian;
    private String diagnosis;
}
