package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.edu.fpt.bdbp.vetservice.entity.DrugType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrugResponse {

    private Integer id; // Đổi từ Long sang Integer cho khớp Entity
    private String code;
    private String name;
    private String unit;
    private Integer quantity;
    private DrugType type; // Bổ sung để FE biết đây là loại thuốc gì
}