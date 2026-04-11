package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedingMealResponseDto {
    private Long id;
    private String mealName;
    private LocalTime mealTime;
    private Integer displayOrder;
    private List<FeedingMealItemResponseDto> items;
}
