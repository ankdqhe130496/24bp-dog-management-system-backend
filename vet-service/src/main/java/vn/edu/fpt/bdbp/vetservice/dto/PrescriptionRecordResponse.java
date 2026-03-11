package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionRecordResponse {
    private Integer id; // Khớp với Integer trong Entity

    // Thông tin thuốc để FE hiển thị tên và đơn vị
    private String drugCode;
    private String drugName;
    private String unit;

    private Integer quantity;
}