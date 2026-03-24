package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SemesterRequest {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
}