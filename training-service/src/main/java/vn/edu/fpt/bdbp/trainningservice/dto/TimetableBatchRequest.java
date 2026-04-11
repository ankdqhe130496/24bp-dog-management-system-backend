package vn.edu.fpt.bdbp.trainningservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TimetableBatchRequest {
    private List<Long> classIds;
    private TimetableRequest timetable;
}