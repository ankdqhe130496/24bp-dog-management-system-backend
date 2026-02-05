package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;
import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Data
public class PrescriptionRecordResponse {

    private Long id;
    private String prescriptionCode;
    private String medicalRecordCode;
    private List<DrugResponse> drugs;
    private String note;
}
