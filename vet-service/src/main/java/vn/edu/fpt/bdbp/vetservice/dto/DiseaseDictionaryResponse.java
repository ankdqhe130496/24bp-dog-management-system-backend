package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiseaseDictionaryResponse {
    private Integer id;

    // Mã bệnh (VD: TIEUHOA_01)
    private String diseaseCode;

    // Nhóm bệnh (Tiêu hóa, Hô hấp, Thần kinh...) [cite: 1, 83, 329]
    private String category;

    // Tên bệnh (VD: Viêm ruột cấp do nhiễm khuẩn) [cite: 1]
    private String diseaseName;

    // Nội dung chi tiết từ tài liệu
    private String causes;
    private String symptoms;
    private String prevention;
    private String treatmentProtocol;
}