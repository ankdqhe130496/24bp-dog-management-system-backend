package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class SyllabusResponse {

    private Long id;
    private String title;
    private String description;
    private String objectives;
    private String assessment;
    private Long subjectId;
    private String subjectName;
    private Integer version;
    private Boolean active;
    private List<SyllabusComponentResponse> components;
    private List<SyllabusWeekResponse> weeks;
    private String createBy;
    private LocalDateTime createAt;
    private String updateBy;
    private LocalDateTime updateAt;
}