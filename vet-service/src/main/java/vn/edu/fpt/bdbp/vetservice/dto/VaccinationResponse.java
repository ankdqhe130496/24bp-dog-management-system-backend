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
public class VaccinationResponse {

    private Integer id;
    private String dogCode;
    private LocalDate vaccinationDate;
    private String veterinarian;
    private String trainer;
    private String drugCode;
}