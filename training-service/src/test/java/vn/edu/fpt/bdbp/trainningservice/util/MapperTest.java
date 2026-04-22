package vn.edu.fpt.bdbp.trainningservice.util;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MapperTest {

    @Test
    void testAllMappers_FullCoverage() {
        // 1. Semester & Major
        Semester semester = new Semester();
        semester.setId(1L); semester.setName("Kỳ 1"); semester.setStartDate(LocalDate.now());
        assertNotNull(Mapper.toSemesterResponse(semester));

        Major major = new Major();
        major.setId(1L); major.setName("K9");
        assertNotNull(Mapper.toMajorResponse(major));

        // 2. Subject & SyllabusSubject
        Subject subject = new Subject();
        subject.setId(10L); subject.setName("Math");
        Syllabus syllabus = new Syllabus();
        syllabus.setId(100L); syllabus.setTitle("Syllabus Test");
        subject.setSyllabuses(List.of(syllabus));
        assertNotNull(Mapper.toSubjectResponse(subject));

        // 3. Grade & Score
        Grade grade = new Grade();
        grade.setId(1L); grade.setSemester(semester); grade.setMajor(major);
        grade.setCreateAt(LocalDateTime.now());
        assertNotNull(Mapper.toGradeResponse(grade));

        SyllabusComponent comp = new SyllabusComponent();
        comp.setId(1L); comp.setName("Final");
        Score score = new Score();
        score.setId(1L); score.setSyllabusComponent(comp); score.setValue(8.5);
        assertNotNull(Mapper.toScoreResponse(score));

        GradeDetail detail = new GradeDetail();
        detail.setSubject(subject); detail.setScores(List.of(score));
        assertNotNull(Mapper.toDetailResponse(detail));

        // 4. SemesterSubject
        SemesterSubject ss = new SemesterSubject();
        ss.setSemester(semester);
        assertNotNull(Mapper.toSemesterSubjectResponse(ss));

        // 5. Timetable & Class
        TimetableEntry te = new TimetableEntry();
        te.setSemester(semester);
        te.setClasses(new ArrayList<>());
        assertNotNull(Mapper.toTimetableResponse(te));

        ClassEntity ce = new ClassEntity();
        ce.setSemester(semester); ce.setDogCodes(List.of("D01"));
        assertNotNull(Mapper.toClassResponse(ce));

        assertNull(Mapper.toClassResponse(null));

        ClassRequest cr = new ClassRequest();
        assertNotNull(Mapper.toClassEntity(cr));
    }

    @Test
    void testSyllabusComplexMapping_Coverage() {
        SyllabusRequest req = new SyllabusRequest();
        req.setTitle("K9 Pro");

        SyllabusComponentRequest parentReq = new SyllabusComponentRequest();
        parentReq.setName("Parent");
        parentReq.setChildren(List.of(new SyllabusComponentRequest()));
        req.setComponents(List.of(parentReq));

        SyllabusWeekRequest weekReq = new SyllabusWeekRequest();
        weekReq.setSlots(List.of(new SlotRequest()));
        req.setWeeks(List.of(weekReq));

        Subject sub = new Subject();
        Syllabus entity = Mapper.toSyllabusEntity(req, sub);
        assertNotNull(entity);

        entity.setSubject(sub);
        entity.setSyllabusWeeks(new ArrayList<>());
        SyllabusComponent compEntity = new SyllabusComponent();
        compEntity.setChildren(new ArrayList<>());
        entity.setSyllabusComponents(List.of(compEntity));

        assertNotNull(Mapper.toSyllabusResponse(entity));
        assertNotNull(Mapper.toSyllabusListResponse(entity));
    }
}