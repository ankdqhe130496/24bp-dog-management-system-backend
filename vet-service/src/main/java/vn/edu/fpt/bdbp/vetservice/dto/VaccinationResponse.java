package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VaccinationResponse {

    private Integer id;
    private String dogCode;
    private LocalDate vaccinationDate;
    private String veterinarian;
    private String trainer;
    private String drugCode;

    // Bổ sung: Tên Vaccine để hiển thị ở FE (ví dụ: Vaccine Dại, Vaccine 7 bệnh)
    private String drugName;

    // Bổ sung: Ghi chú phản ứng sau tiêm hoặc lịch nhắc lại
    private String note;
}