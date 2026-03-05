package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Response khi tìm list chó con theo cặp đôi: thông tin cặp đôi + danh sách chó thuộc cặp.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CoupleDogsResponseDto {
    private CoupleResponseDto couple;
    private List<DogResponseDto> dogs;
}
