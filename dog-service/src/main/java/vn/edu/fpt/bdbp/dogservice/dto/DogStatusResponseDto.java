package vn.edu.fpt.bdbp.dogservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Một dòng trong bảng tra cứu trạng thái chó (24dp_dms_dog_status). */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogStatusResponseDto {
    private Long id;
    private String statusName;
}
