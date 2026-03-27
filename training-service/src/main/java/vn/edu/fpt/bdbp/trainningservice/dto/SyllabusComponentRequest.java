package vn.edu.fpt.bdbp.trainningservice.dto;


import lombok.Data;

import java.util.List;

@Data
public class SyllabusComponentRequest {

    private String name;
    private Double weight;

    private List<SyllabusComponentRequest> children;
}