package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClassResponse {

    private Long id;
    private String classCode;
    private String name;
    private Long semesterId;
    private String semesterName;
    private Long majorId;
    private String majorName;
    private Integer maxStudents;
    private Integer currentStudents;
    private String teacherName;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Boolean active;
    private List<String> dogCodes;        // danh sách mã chó trong lớp
}