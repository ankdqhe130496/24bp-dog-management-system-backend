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
public class DewormingResponse {

    private Integer id;
    private String dogCode;
    private String parasiteType;
    private String drugCode;
    private String drugName; // Bổ sung: Để FE hiển thị tên thuốc (Drontal, NexGard...)
    private LocalDate dewormingDate;
    private String veterinarian;
    private String trainer;
    private String note; // Bổ sung: Ghi chú lâm sàng cho lần tẩy giun
}