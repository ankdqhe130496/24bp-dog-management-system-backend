package vn.edu.fpt.bdbp.trainningservice.util;

import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;

public class Mapper {
    public static SemesterResponse toSemesterResponse(Semester s) {
        return SemesterResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .startDate(s.getStartDate())
                .endDate(s.getEndDate())
                .build();
    }

    public static SubjectResponse toSubjectResponse(Subject s) {
        return SubjectResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .active(s.isActive())
                .description(s.getDescription())
                .weight(s.getWeight())
                .build();
    }

    public static ScoreComponentResponse toComponentResponse(ScoreComponent c) {
        return ScoreComponentResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .build();
    }

    public static ComponentWeightResponse toWeightResponse(ComponentWeight w) {
        return ComponentWeightResponse.builder()
                .id(w.getId())
                .semesterId(w.getSemester().getId())
                .componentId(w.getComponent().getId())
                .weight(w.getWeight())
                .build();
    }

    public static ScoreResponse toScoreResponse(Score s) {
        return ScoreResponse.builder()
                .id(s.getId())
                .componentWeightId(s.getComponentWeight().getId())
                .componentName(s.getComponentWeight().getComponent().getName())
                .value(s.getValue())
                .build();
    }

    public static GradeDetailResponse toDetailResponse(GradeDetail d) {
        return GradeDetailResponse.builder()
                .subjectId(d.getSubject().getId())
                .subjectName(d.getSubject().getName())
                .averageScore(d.getAverageScore())
                .scores(d.getScores()
                        .stream()
                        .map(Mapper::toScoreResponse)
                        .toList())
                .build();
    }

    public static GradeResponse toGradeResponse(Grade g) {
        return GradeResponse.builder()
                .id(g.getId())
                .dogId(g.getDogId())
                .dogCode(g.getDogCode())
                .dogName(g.getDogName())
                .semesterId(g.getSemester().getId())
                .semesterName(g.getSemester().getName())
                .majorId(g.getMajor().getId())
                .majorName(g.getMajor().getName())
                .average(g.getAverage())
                .status(g.getStatus())
                .createBy(g.getCreateBy())
                .createAt(g.getCreateAt())
                .confirmBy(g.getConfirmBy())
                .confirmAt(g.getConfirmAt())
                .approveBy(g.getApproveBy())
                .approveAt(g.getApproveAt())
                .build();
    }

    public static MajorResponse toMajorResponse(Major m) {
        return MajorResponse.builder()
                .id(m.getId())
                .name(m.getName())
                .build();
    }

    public static SemesterSubjectResponse toSemesterSubjectResponse(SemesterSubject ss) {
        return SemesterSubjectResponse.builder()
                .id(ss.getId())
                .semesterId(ss.getSemester().getId())
                .subjectId(ss.getSubject().getId())
                .majorId(ss.getMajor() != null ? ss.getMajor().getId() : null)
                .build();
    }

}
