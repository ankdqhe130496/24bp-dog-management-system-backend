package vn.edu.fpt.bdbp.dogservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;

@Getter
@Setter
public class CoupleStatusUpdateDto {
    @NotNull
    private CoupleStatus status;
}
