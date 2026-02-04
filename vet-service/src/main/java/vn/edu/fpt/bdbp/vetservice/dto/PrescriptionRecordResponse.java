package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrescriptionRecordResponse {

    private Long id;
    private String prescriptionCode;
    private String medicalRecordCode;
    private List<DrugResponse> drugs;
    private String note;
}
