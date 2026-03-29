package vn.edu.fpt.bdbp.vetservice.dto;

import lombok.Data;

@Data
public class DiseaseDictionaryRequest {
    private String diseaseCode;
    private String category;
    private String diseaseName;
    private String causes;
    private String symptoms;
    private String prevention;
    private String treatmentProtocol;
}