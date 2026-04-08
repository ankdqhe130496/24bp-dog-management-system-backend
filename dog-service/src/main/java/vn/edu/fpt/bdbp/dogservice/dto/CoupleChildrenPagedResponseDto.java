package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CoupleChildrenPagedResponseDto {
    private CoupleResponseDto couple;
    private PagedResponseDto<DogResponseDto> dogs;
}
