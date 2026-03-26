package vn.edu.fpt.bdbp.trainningservice.util;

import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Mapper {
    public static SemesterResponse toSemesterResponse(Semester s) {
        return SemesterResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .startDate(s.getStartDate())
                .endDate(s.getEndDate())
                .active(s.isActive())
                .build();
    }

    public static SubjectResponse toSubjectResponse(Subject s) {
        return SubjectResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .active(s.isActive())
                .description(s.getDescription())
                .weight(s.getWeight())
                .syllabuses(s.getSyllabuses().stream().map(Mapper::toSyllabusSubjectResponse).toList())
                .build();
    }

    public static SyllabusSubjectResponse toSyllabusSubjectResponse(Syllabus syllabus){
        return SyllabusSubjectResponse.builder()
                .id(syllabus.getId())
                .title(syllabus.getTitle())
                .version(syllabus.getVersion())
                .active(syllabus.getActive())
                .build();
    }

    public static ScoreResponse toScoreResponse(Score s) {
        return ScoreResponse.builder()
                .id(s.getId())
                .componentWeightId(s.getSyllabusComponent().getId())
                .componentName(s.getSyllabusComponent().getName())
                .value(s.getValue())
                .build();
    }

    public static GradeDetailResponse toDetailResponse(GradeDetail d) {
        return GradeDetailResponse.builder()
                .subjectId(d.getSubject().getId())
                .subjectName(d.getSubject().getName())
                .averageScore(d.getAverageScore())
                .weight(d.getWeight())
                .syllabusId(d.getSyllabus() == null ? null : d.getSyllabus().getId())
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
                .createAt(DateUtil.format(g.getCreateAt()))
                .confirmBy(g.getConfirmBy())
                .confirmAt(DateUtil.format(g.getConfirmAt()))
                .approveBy(g.getApproveBy())
                .approveAt(DateUtil.format(g.getApproveAt()))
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
                .subjectId(ss.getSubject() == null ? null : ss.getSubject().getId())
                .subjectName(ss.getSubject() == null ? null : ss.getSubject().getName())
                .syllabusId(ss.getSyllabus() == null ? null : ss.getSyllabus().getId())
                .syllabusName(ss.getSyllabus() == null ? null : ss.getSyllabus().getTitle())
                .subjectWeight(ss.getWeight())
                .build();
    }

    public static Syllabus toSyllabusEntity(SyllabusRequest request, Subject subject) {
        Syllabus syllabus = new Syllabus();

        syllabus.setTitle(request.getTitle());
        syllabus.setDescription(request.getDescription());
        syllabus.setObjectives(request.getObjectives());
        syllabus.setAssessment(request.getAssessment());
        syllabus.setSubject(subject);

        // ===== COMPONENT (TREE) =====
        if (request.getComponents() != null) {
            List<SyllabusComponent> components = request.getComponents().stream()
                    .map(c -> buildComponentTree(c, null, syllabus))
                    .collect(Collectors.toList());

            syllabus.setSyllabusComponents(components);
        }

        // ===== WEEK + SLOT =====
        if (request.getWeeks() != null) {
            List<SyllabusWeek> weeks = request.getWeeks().stream().map(wReq -> {

                SyllabusWeek w = new SyllabusWeek();
                w.setWeekNumber(wReq.getWeekNumber());
                w.setTopic(wReq.getTopic());
                w.setContent(wReq.getContent());
                w.setSyllabus(syllabus);

                // 🔥 SLOT
                if (wReq.getSlots() != null) {
                    List<Slot> slots = wReq.getSlots().stream().map(sReq -> {
                        Slot slot = new Slot();
                        slot.setTitle(sReq.getTitle());
                        slot.setSlotOrder(sReq.getSlotOrder());
                        slot.setWeek(w);
                        return slot;
                    }).collect(Collectors.toList());

                    w.setSlots(slots);
                }

                return w;

            }).collect(Collectors.toList());

            syllabus.setSyllabusWeeks(weeks);
        }

        return syllabus;
    }

    private static SyllabusComponent buildComponentTree(
            SyllabusComponentRequest request,
            SyllabusComponent parent,
            Syllabus syllabus
    ) {
        SyllabusComponent entity = new SyllabusComponent();

        entity.setName(request.getName());
        entity.setWeight(request.getWeight());
        entity.setParent(parent);
        entity.setSyllabus(syllabus);

        List<SyllabusComponent> children = new ArrayList<>();

        if (request.getChildren() != null && !request.getChildren().isEmpty()) {
            for (SyllabusComponentRequest childReq : request.getChildren()) {
                children.add(buildComponentTree(childReq, entity, syllabus));
            }
        }

        entity.setChildren(children);

        return entity;
    }

    public static SyllabusResponse toSyllabusResponse(Syllabus syllabus) {
        return SyllabusResponse.builder()
                .id(syllabus.getId())
                .title(syllabus.getTitle())
                .description(syllabus.getDescription())
                .objectives(syllabus.getObjectives())
                .assessment(syllabus.getAssessment())
                .subjectId(syllabus.getSubject().getId())
                .version(syllabus.getVersion())
                .active(syllabus.getActive())
                .components(
                        syllabus.getSyllabusComponents().stream()
                                .filter(c -> c.getParent() == null) // 🔥 root
                                .map(Mapper::mapComponentTree)
                                .collect(Collectors.toList())
                )
                .weeks(
                        syllabus.getSyllabusWeeks().stream().map(w ->
                                SyllabusWeekResponse.builder()
                                        .id(w.getId())
                                        .weekNumber(w.getWeekNumber())
                                        .topic(w.getTopic())
                                        .content(w.getContent())
                                        .slots(
                                                w.getSlots() == null ? List.of() :
                                                        w.getSlots().stream().map(s ->
                                                                SlotResponse.builder()
                                                                        .id(s.getId())
                                                                        .title(s.getTitle())
                                                                        .duration(s.getDuration())
                                                                        .build()
                                                        ).collect(Collectors.toList())
                                        )
                                        .build()
                        ).collect(Collectors.toList())
                )
                .createBy(syllabus.getCreateBy())
                .createAt(syllabus.getCreateAt())
                .updateBy(syllabus.getUpdateBy())
                .updateAt(syllabus.getUpdateAt())
                .build();
    }

    public static SyllabusComponentResponse toSyllabusComponentResponse (SyllabusComponent component){
        return SyllabusComponentResponse.builder()
                .id(component.getId())
                .name(component.getName())
                .weight(component.getWeight())
                .build();
    }

    private static SyllabusComponentResponse mapComponentTree(SyllabusComponent c) {

        return SyllabusComponentResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .weight(c.getWeight())
                .children(
                        c.getChildren() == null ? List.of() :
                                c.getChildren().stream()
                                        .map(Mapper::mapComponentTree)
                                        .collect(Collectors.toList())
                )
                .build();
    }

    public static SlotResponse toSlotResponse(Slot slot) {
        return  SlotResponse.builder()
                .title(slot.getTitle())
                .duration(slot.getDuration())
                .id(slot.getId())
                .build();
    }

    public static TimetableResponse toResponse(TimetableEntry e) {
        return TimetableResponse.builder()
                .id(e.getId())
                .date(e.getDate())
                .startTime(e.getStartTime())
                .endTime(e.getEndTime())
                .slotIndex(e.getSlotIndex())
                .subjectName(e.getSubjectName())
                .teacher(e.getTeacher())
                .location(e.getLocation())
                .note(e.getNote())
                .syllabusSlotId(
                        e.getSyllabusSlot() != null ? e.getSyllabusSlot().getId() : null
                )
                .build();
    }

    public static Season toEntity(SeasonRequest req) {
        Season s = new Season();

        s.setName(req.getName());
        s.setStartTime(req.getStartTime());
        s.setEndTime(req.getEndTime());
        s.setSlotDuration(req.getSlotDuration());
        s.setBreakBetweenSlots(req.getBreakBetweenSlots());
        s.setActive(true);

        if (req.getBreaks() != null) {
            List<SeasonBreak> breaks = req.getBreaks().stream().map(b -> {
                SeasonBreak sb = new SeasonBreak();
                sb.setName(b.getName());
                sb.setStartTime(b.getStartTime());
                sb.setEndTime(b.getEndTime());
                sb.setSeason(s);
                return sb;
            }).toList();

            s.setBreaks(breaks);
        }

        return s;
    }
}
