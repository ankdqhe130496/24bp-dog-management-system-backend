package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.service.GradeService;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final SubjectRepository subjectRepository;
    private final ScoreComponentRepository componentRepository;
    private final SemesterRepository semesterRepository;
    private final ComponentWeightRepository weightRepository;
    private final MajorRepository majorRepository;
    private final GradeDetailRepository gradeDetailRepository;
    private final SemesterSubjectService semesterSubjectService;

    @Override
    @Transactional
    public void createGrades(List<DogGradeRequest> dogs, Long majorId, Long semesterId) {

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException("Semester not found"));

        Major major = majorRepository.findById(majorId)
                .orElseThrow(() -> new BadRequestException("Major not found"));
        List<Subject> subjects = semesterSubjectService.getSubjectsIncludingCommon(semesterId,majorId);
        for (DogGradeRequest dog : dogs) {
            Grade grade = new Grade();
            grade.setDogId(dog.getDogId());
            grade.setDogCode(dog.getDogCode());
            grade.setDogName(dog.getDogName());

            grade.setMajor(major);
            grade.setSemester(semester);
            List<GradeDetail> gradeDetails = new ArrayList<>();
            for(Subject s: subjects){
                GradeDetail gradeDetail = new GradeDetail();
                gradeDetail.setGrade(grade);
                gradeDetail.setSubject(s);
                gradeDetail.setWeight(s.getWeight());
                gradeDetails.add(gradeDetail);
            }
            if (!gradeDetails.isEmpty()){
                grade.setDetails(gradeDetails);
            }
            gradeRepository.save(grade);
        }
    }

    // ================= ADD SCORE =================
    @Override
    public void addScore(Long gradeId, Long subjectId, Long componentId, Double value) {

        Grade grade = getGradeOrThrow(gradeId);
        Subject subject = getSubjectOrThrow(subjectId);
        ScoreComponent component = getComponentOrThrow(componentId);

        GradeDetail detail = getOrCreateDetail(grade, subject);

        Score score = new Score();
        score.setComponent(component);
        score.setValue(value);

        detail.addScore(score);

        calculateAverageInternal(grade, detail);

        gradeRepository.save(grade);
    }

    // ================= CALCULATE =================
    @Override
    public Double calculateAverage(Long gradeId, Long subjectId) {

        Grade grade = getGradeOrThrow(gradeId);

        GradeDetail detail = grade.getDetails().stream()
                .filter(d -> d.getSubject().getId().equals(subjectId))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Subject không thuộc grade"));

        double result = calculateAverageInternal(grade, detail);

        gradeRepository.save(grade);

        return result;
    }

    @Override
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    @Override
    public List<GradeDetail> getDetailByGradeId(Long gradeId) {
        return getGradeOrThrow(gradeId).getDetails();
    }

    // ================= PRIVATE METHODS =================

    private Grade getGradeOrThrow(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Grade không tồn tại"));
    }

    private Subject getSubjectOrThrow(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Subject không tồn tại"));
    }

    private ScoreComponent getComponentOrThrow(Long id) {
        return componentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Component không tồn tại"));
    }

    private GradeDetail getOrCreateDetail(Grade grade, Subject subject) {

        return grade.getDetails().stream()
                .filter(d -> d.getSubject().getId().equals(subject.getId()))
                .findFirst()
                .orElseGet(() -> {
                    GradeDetail newDetail = new GradeDetail();
                    newDetail.setSubject(subject);
                    grade.addDetail(newDetail);
                    return newDetail;
                });
    }

    private double calculateAverageInternal(Grade grade, GradeDetail detail) {

        List<ComponentWeight> weights =
                weightRepository.findBySemester_Id(grade.getSemester().getId());

        Map<Long, Integer> weightMap = weights.stream()
                .collect(Collectors.toMap(
                        w -> w.getComponent().getId(),
                        ComponentWeight::getWeight
                ));

        Map<Long, List<Score>> grouped =
                detail.getScores().stream()
                        .collect(Collectors.groupingBy(
                                s -> s.getComponent().getId()
                        ));

        double total = 0;
        double totalAvg = 0;
        int totalWeight = 0;
        for (Map.Entry<Long, List<Score>> entry : grouped.entrySet()) {

            double avg = entry.getValue().stream()
                    .mapToDouble(Score::getValue)
                    .average()
                    .orElse(0);

            int weight = weightMap.getOrDefault(entry.getKey(), 0);
            totalWeight += weight;
            totalAvg += avg * weight;
        }
        total = totalAvg/(totalWeight <= 0 ? 1 : totalWeight);
        detail.setAverageScore(total);

        return total;
    }

    @Override
    public List<SubjectWithDogsResponse> getSubjectsWithDogs(Long semesterId, Long majorId) {

        List<Grade> grades = gradeRepository.findAllWithDetails(semesterId, majorId);
        // Map: subjectId -> SubjectWithDogsResponse
        Map<Long, SubjectWithDogsResponse> subjectMap = new HashMap<>();
        for (Grade grade : grades) {
            Long dogId = grade.getDogId();
            String dogCode = grade.getDogCode();
            String dogName = grade.getDogName();
            for (GradeDetail detail : grade.getDetails()) {
                Long subjectId = detail.getSubject().getId();
                String subjectName = detail.getSubject().getName();
                // Lấy hoặc tạo subject
                SubjectWithDogsResponse subjectRes = subjectMap.computeIfAbsent(
                        subjectId,
                        id -> new SubjectWithDogsResponse(id, subjectName, new ArrayList<>())
                );
                // Tìm dog trong subject chưa
                DogGradeResponse dogRes = subjectRes.getDogs().stream()
                        .filter(d -> d.getDogId().equals(dogId))
                        .findFirst()
                        .orElseGet(() -> {
                            DogGradeResponse newDog = new DogGradeResponse();
                            newDog.setDogId(dogId);
                            newDog.setDogCode(dogCode);
                            newDog.setDogName(dogName);
                            newDog.setScore(new ArrayList<>());
                            subjectRes.getDogs().add(newDog);
                            return newDog;
                        });

                // Add score
                dogRes.setScore(detail.getScores().stream().map(Mapper::toScoreResponse).toList());
            }
        }
        return new ArrayList<>(subjectMap.values());
    }
}