package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Data;
import vn.edu.fpt.bdbp.trainningservice.entity.SyllabusComponent;

import java.util.ArrayList;
import java.util.List;

@Data
public class SyllabusRequest {

    private String title;
    private String description;
    private String objectives;
    private String assessment;
    private Long subjectId;
    private List<SyllabusComponentRequest> components;
    private List<SyllabusWeekRequest> weeks;

}