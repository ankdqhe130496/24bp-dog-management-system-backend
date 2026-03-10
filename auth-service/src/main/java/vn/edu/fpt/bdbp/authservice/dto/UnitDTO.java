package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class UnitDTO {
    private Long id;
    private String unitName;
    private String unitCode;
    private Long parent_id;
}
