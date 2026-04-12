package vn.edu.fpt.bdbp.trainningservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SlotRequest {
    @NotBlank(message = "{slot.title.required}")
    private String title;

    @Min(value = 1, message = "{slot.duration.min}")
    private int duration;

//    @Min(value = 1, message = "{slot.order.min}")
    private int slotOrder;

    @NotNull(message = "{slot.weekId.required}")
    private Long weekId;
}