package vn.edu.fpt.bdbp.authservice.dto;

import lombok.Data;

@Data
public class UnitDTO {
    private Long id;
    private String name;
    private String code;
    private Long parent_id;
}
