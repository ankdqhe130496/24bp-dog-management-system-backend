package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;

import java.time.LocalDate;

/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Data
public class DewormingResponse {

    private Integer id;
    private String dogCode;
    private String parasiteType;
    private String drugCode;
    private LocalDate dewormingDate;
    private String veterinarian;
    private String trainer;
}