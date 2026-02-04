package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;

@Data
public class DrugResponse {

    private Long id;
    private String drugCode;
    private String drugName;
    private String unit;
    private Integer quantity;
}

