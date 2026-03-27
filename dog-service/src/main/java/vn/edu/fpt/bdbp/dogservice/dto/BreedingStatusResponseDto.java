package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.entity.BreedingStatusCode;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BreedingStatusResponseDto {
    private Long id;
    private BreedingStatusCode code;
    private String name;
}

