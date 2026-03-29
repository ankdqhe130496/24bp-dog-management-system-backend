package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SyllabusComponentResponse {

    private Long id;
    private String name;
    private Double weight;
    private List<SyllabusComponentResponse> children;
}