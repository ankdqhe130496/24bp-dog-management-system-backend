package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.common.util.DateUtil;
import vn.edu.fpt.bdbp.trainningservice.client.DogServiceClient;
import vn.edu.fpt.bdbp.trainningservice.dto.*;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.service.GradeService;
import vn.edu.fpt.bdbp.trainningservice.util.GradeStatus;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.io.ByteArrayOutputStream;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final SubjectRepository subjectRepository;
    private final SemesterRepository semesterRepository;
    private final MajorRepository majorRepository;
    private final SemesterSubjectRepository semesterSubjectRepository;
    private final SyllabusComponentRepository syllabusComponentRepository;
    private final MessageUtil messageUtil;
    private final ScoreRepository scoreRepository;
    private final DogServiceClient dogServiceClient;

    @Override
    @Transactional
    public void createGrades(List<DogGradeRequest> dogs, Long majorId, Long semesterId, String username) {

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));

        Major major = majorRepository.findById(majorId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.MAJOR_NOT_EXIST)));
        for (DogGradeRequest dog : dogs) {
            if(gradeRepository.existsByDogCodeAndSemesterIdAndStatus(dog.getDogCode(), semesterId, 2)){
                throw new BadRequestException(messageUtil.getMessage(MessageConstants.GRADE_REQUEST_DOG_EXIST, dog.getDogCode()));
            }
            Grade grade = new Grade();
            grade.setDogId(dog.getDogId());
            grade.setDogCode(dog.getDogCode());
            grade.setDogName(dog.getDogName());
            grade.setStatusEnum(GradeStatus.READY);
            grade.setMajor(major);
            grade.setSemester(semester);
            grade.setCreateAt(DateUtil.now());
            grade.setCreateBy(username);
            gradeRepository.save(grade);
        }
    }

    @Override
    @Transactional
    public void updateScore(Long scoreId, Double newValue) {
        // 1. Tìm và cập nhật điểm
        Score score = scoreRepository.findById(scoreId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy điểm số"));

        score.setValue(newValue);
        scoreRepository.saveAndFlush(score);
        GradeDetail detail = score.getGradeDetail();
        calculateAverageGradeDetail(detail);
        calculateGrade(detail.getGrade());
        gradeRepository.save(detail.getGrade());
    }

    @Override
    public void addScore(Long gradeId, Long subjectId, Long componentWeightId, Double value) {

        Grade grade = getGradeOrThrow(gradeId);
        Subject subject = getSubjectOrThrow(subjectId);
        SyllabusComponent syllabusComponent = getSyllabusComponentOrThrow(componentWeightId);
        if(!syllabusComponent.getChildren().isEmpty()){
            throw new BadRequestException(messageUtil.getMessage(MessageConstants.SCORE_ADD_FAIL));
        }
        GradeDetail detail = getOrCreateDetail(grade, subject);
        Score score = new Score();
        score.setSyllabusComponent(syllabusComponent);
        score.setValue(value);
        detail.addScore(score);
        calculateAverageGradeDetail(detail);
        calculateGrade(grade);
        gradeRepository.save(grade);
    }

    @Override
    public Double calculateAverage(Long gradeId, Long subjectId) {

        Grade grade = getGradeOrThrow(gradeId);
        GradeDetail detail = grade.getDetails().stream()
                .filter(d -> d.getSubject().getId().equals(subjectId))
                .findFirst()
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.GRADE_SUBJECT_NOT_EXIST)));
        double result = calculateAverageGradeDetail(detail);
        gradeRepository.save(grade);
        return result;
    }

    @Override
    @Transactional
    public void updateClass(Long id, ClassRequest request, String username) {

    }

    private double calculateAverageGradeDetail(GradeDetail detail) {

        Map<Long, List<Score>> grouped = detail.getScores().stream()
                .collect(Collectors.groupingBy(s -> s.getSyllabusComponent().getId()));
        List<SyllabusComponent> roots =
                syllabusComponentRepository.findBySyllabusIdAndParentIsNull(detail.getSyllabus().getId());
        double total = 0;
        for (SyllabusComponent root : roots) {
            total += calculateComponentScore(root, grouped) * root.getWeight();
        }
        detail.setAverageScore(total);
        return total;
    }

    private double calculateComponentScore(
            SyllabusComponent component,
            Map<Long, List<Score>> grouped
    ) {
        if (component.getChildren() == null || component.getChildren().isEmpty()) {
            List<Score> scores = grouped.get(component.getId());

            if (scores == null || scores.isEmpty()) return 0;

            return scores.stream()
                    .mapToDouble(Score::getValue)
                    .average()
                    .orElse(0);
        }
        double numerator = 0;
        double denominator = 0;

        for (SyllabusComponent child : component.getChildren()) {
            double childScore = calculateComponentScore(child, grouped);
            double weight = child.getWeight(); // 1, 2 hoặc 0.4, 0.6
            numerator += childScore * weight;
            denominator += weight;
        }
        if (denominator == 0) return 0;
        return numerator / denominator;
    }

    private void calculateGrade(Grade grade){
        double total;
        double totalAvg = 0;
        int totalWeight = 0;
        for (GradeDetail gradeDetail: grade.getDetails()) {
            double value = gradeDetail.getAverageScore();
            int weight = gradeDetail.getWeight();
            totalWeight += weight;
            totalAvg += value * weight;
        }
        total = totalAvg/(totalWeight <= 0 ? 1 : totalWeight);
        grade.setAverage(total);
    }

    @Override
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    @Override
    public Page<Grade> getAllGrades(Integer status,String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return gradeRepository.findRequestsWithFilter(status, search, pageable);
    }

    @Override
    public List<GradeDetail> getDetailByGradeId(Long gradeId) {
        return getGradeOrThrow(gradeId).getDetails();
    }

    private Grade getGradeOrThrow(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.GRADE_NOT_EXIST)));
    }

    private Subject getSubjectOrThrow(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));
    }

    private SyllabusComponent getSyllabusComponentOrThrow(Long id) {
        return syllabusComponentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.COMPONENT_NOT_EXIST)));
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

    @Override
    public List<SubjectWithDogsResponse> getSubjectsWithDogs(Long semesterId, Long majorId) {

        List<Grade> grades = gradeRepository.findAllWithDetails(semesterId, majorId);
        Map<Long, SubjectWithDogsResponse> subjectMap = new HashMap<>();
        for (Grade grade : grades) {
            Long dogId = grade.getDogId();
            String dogCode = grade.getDogCode();
            String dogName = grade.getDogName();
            for (GradeDetail detail : grade.getDetails()) {
                Long subjectId = detail.getSubject().getId();
                String subjectName = detail.getSubject().getName();
                SubjectWithDogsResponse subjectRes = subjectMap.computeIfAbsent(
                        subjectId,
                        id -> new SubjectWithDogsResponse(id, subjectName, new ArrayList<>())
                );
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

    @Override
    public Page<SubjectWithDogsResponse> getSubjectsWithDogs(
            Long semesterId, Long majorId, int page, int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Grade> grades = gradeRepository.findAllWithDetails(semesterId, majorId, pageable);
        Map<Long, SubjectWithDogsResponse> subjectMap = new HashMap<>();
        for (Grade grade : grades) {
            Long dogId = grade.getDogId();
            String dogCode = grade.getDogCode();
            String dogName = grade.getDogName();
            for (GradeDetail detail : grade.getDetails()) {
                Long subjectId = detail.getSubject().getId();
                String subjectName = detail.getSubject().getName();
                SubjectWithDogsResponse subjectRes = subjectMap.computeIfAbsent(
                        subjectId,
                        id -> new SubjectWithDogsResponse(id, subjectName, new ArrayList<>())
                );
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
                dogRes.getScore().addAll(
                        detail.getScores().stream()
                                .map(Mapper::toScoreResponse)
                                .toList()
                );
            }
        }
        List<SubjectWithDogsResponse> content = new ArrayList<>(subjectMap.values());
        return new PageImpl<>(
                content,
                pageable,
                grades.getTotalElements()
        );
    }

    @Override
    @Transactional
    public void importScore(MultipartFile file, Long componentId, Long semesterId, Long subjectId) {
        List<String> errors = new ArrayList<>();
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);
            SyllabusComponent componentWeight = syllabusComponentRepository.findById(componentId)
                    .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.COMPONENT_NOT_EXIST)));
            List<String> dogCodes = new ArrayList<>();
            Map<Integer, Double> scoreMap = new HashMap<>();
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                try {
                    String dogCode = row.getCell(0).getStringCellValue().trim();
                    Double score = row.getCell(1).getNumericCellValue();
                    dogCodes.add(dogCode);
                    scoreMap.put(i, score);
                } catch (Exception e) {
                    errors.add(messageUtil.getMessage(MessageConstants.EXCEL_ROW_INVALID_FORMAT, i));
                }
            }
            List<Grade> grades = gradeRepository
                    .findByDogCodeInAndSemesterIdAndStatus(dogCodes, semesterId, 2);

            Map<String, Grade> gradeMap = grades.stream()
                    .collect(Collectors.toMap(Grade::getDogCode, g -> g));
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                try {
                    String dogCode = row.getCell(0).getStringCellValue().trim();
                    Double scoreValue = scoreMap.get(i);

                    Grade grade = gradeMap.get(dogCode);
                    if (grade == null) {
                        errors.add(messageUtil.getMessage(MessageConstants.EXCEL_ROW_DOG_NOT_FOUND, dogCode));
                        continue;
                    }
                    GradeDetail detail = grade.getDetails().stream()
                            .filter(d -> d.getSubject().getId().equals(subjectId))
                            .findFirst()
                            .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.GRADEDETAIL_NOT_EXIST)));
                    Score newScore = new Score();
                    newScore.setSyllabusComponent(componentWeight);
                    newScore.setValue(scoreValue);
                    detail.addScore(newScore);
                    calculateAverageGradeDetail(detail);;
                    calculateGrade(grade);
                } catch (Exception e) {
                    errors.add(messageUtil.getMessage(MessageConstants.EXCEL_ROW_ACCESS_FAIL, i));
                }
            }
            if (!errors.isEmpty()) {
                throw new RuntimeException(messageUtil.getMessage(MessageConstants.EXCEL_IMPORT_FAIL) + errors);
            }
        } catch (Exception e) {
            throw new RuntimeException(messageUtil.getMessage(MessageConstants.EXCEL_IMPORT_FAIL) + e.getMessage());
        }
    }

    @Override
    public Page<Grade> findByStatus(int status, String search, Long semesterId, Long majorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return gradeRepository.findWithFilter(status, search, semesterId, majorId, pageable);
    }

    @Override
    public byte[] exportIndividualGrade(Long gradeId) {
        Grade grade = gradeRepository.findById(gradeId)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy dữ liệu điểm"));

        List<GradeDetail> details = grade.getDetails() != null ? grade.getDetails() : new ArrayList<>();

        int maxScores = 0;
        for (GradeDetail d : details) {
            if (d.getScores() != null) {
                maxScores = Math.max(maxScores, d.getScores().size());
            }
        }

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Ket_qua_hoc_tap");

            // --- HEADER THÔNG TIN ---
            Row infoRow = sheet.createRow(0);
            infoRow.createCell(0).setCellValue("KẾT QUẢ HUẤN LUYỆN: " + (grade.getDogName() != null ? grade.getDogName().toUpperCase() : ""));
            infoRow.createCell(2).setCellValue("Mã: " + grade.getDogCode());

            // --- HEADER BẢNG ĐIỂM ---
            Row header = sheet.createRow(2);
            int col = 0;
            header.createCell(col++).setCellValue("STT");
            header.createCell(col++).setCellValue("MÔN HỌC");

            for (int i = 1; i <= maxScores; i++) {
                header.createCell(col++).setCellValue("ĐIỂM TP " + i);
            }

            header.createCell(col++).setCellValue("TRỌNG SỐ");
            header.createCell(col++).setCellValue("TRUNG BÌNH");
            header.createCell(col++).setCellValue("XẾP LOẠI");

            // --- DỮ LIỆU ---
            int rowIdx = 3;
            for (int i = 0; i < details.size(); i++) {
                GradeDetail d = details.get(i);
                Row row = sheet.createRow(rowIdx++);
                int c = 0;

                row.createCell(c++).setCellValue(i + 1);
                row.createCell(c++).setCellValue(d.getSubject() != null ? d.getSubject().getName() : "");

                List<Score> scores = d.getScores() != null ? d.getScores() : new ArrayList<>();
                for (int j = 0; j < maxScores; j++) {
                    if (j < scores.size()) {
                        row.createCell(c++).setCellValue(scores.get(j).getValue());
                    } else {
                        row.createCell(c++).setCellValue("-");
                    }
                }

                row.createCell(c++).setCellValue(d.getWeight());
                row.createCell(c++).setCellValue(d.getAverageScore());
                row.createCell(c++).setCellValue(getXepLoai(d.getAverageScore()));
            }

            Row totalRow = sheet.createRow(rowIdx + 1);
            org.apache.poi.ss.usermodel.Cell totalCell = totalRow.createCell(0);
            double finalAvg = grade.getAverage();
            String rankStr = getXepLoai(finalAvg);

            totalCell.setCellValue(String.format("ĐIỂM TỔNG KẾT TOÀN KHÓA: %.2f - XẾP LOẠI: %s", finalAvg, rankStr));

            if (col > 0) {
                sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(rowIdx + 1, rowIdx + 1, 0, col - 1));
            }

            workbook.write(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi tạo file Excel: " + e.getMessage());
        }
    }

    @Override
    public byte[] exportMajorGrades(Long semesterId, Long majorId) {
        List<Grade> grades = gradeRepository.findAllWithDetails(semesterId, majorId);

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Bang_diem_tong_hop");

            // Header cho bảng Ma trận (Matrix)
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("STT");
            header.createCell(1).setCellValue("Mã chó");
            header.createCell(2).setCellValue("Tên chó");
            header.createCell(3).setCellValue("Điểm trung bình khóa");

            int rowIdx = 1;
            for (int i = 0; i < grades.size(); i++) {
                Grade g = grades.get(i);
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(i + 1);
                row.createCell(1).setCellValue(g.getDogCode());
                row.createCell(2).setCellValue(g.getDogName());
                row.createCell(3).setCellValue(g.getAverage());
            }

            workbook.write(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xuất bảng điểm tổng hợp");
        }
    }

    @Override
    public void updateSatus(Long gradeId, int status, String username) {
        Grade grade = gradeRepository.findById(gradeId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.GRADE_NOT_EXIST)));
        GradeStatus current = grade.getStatusEnum();
        GradeStatus target = GradeStatus.fromValue(status);
        if(gradeRepository.existsByDogCodeAndSemesterIdAndStatus(grade.getDogCode(), grade.getSemester().getId(), GradeStatus.APPROVED.getValue()) && target != GradeStatus.REJECTED){
            throw new BadRequestException(messageUtil.getMessage(MessageConstants.GRADE_REQUEST_DOG_EXIST, grade.getDogCode()));
        }
        switch (target) {
            case CONFIRMED: // confirm
                if (current != GradeStatus.READY) {
                    throw new BadRequestException(messageUtil.getMessage(MessageConstants.STATUS_INVALID));
                }
                grade.setConfirmBy(username);
                grade.setConfirmAt(DateUtil.now());
                grade.setStatusEnum(GradeStatus.CONFIRMED);
                try {

                    dogServiceClient.syncDogMajorAndStatus(grade.getDogCode(), grade.getMajor().getName(), 5L);
                } catch (Exception e) {
                }
                break;

            case APPROVED: // approved
                if (current != GradeStatus.CONFIRMED) {
                    throw new BadRequestException(messageUtil.getMessage(MessageConstants.STATUS_INVALID));
                }
                grade.setStatusEnum(GradeStatus.APPROVED);
                List<SemesterSubject> subjects = semesterSubjectRepository.findBySemesterAndMajorOrDefault(grade.getSemester().getId(),grade.getMajor().getId());
                List<GradeDetail> gradeDetails = new ArrayList<>();
                for(SemesterSubject s: subjects){
                    GradeDetail gradeDetail = new GradeDetail();
                    gradeDetail.setGrade(grade);
                    gradeDetail.setSubject(s.getSubject());
                    gradeDetail.setWeight(s.getWeight());
                    gradeDetail.setSyllabus(s.getSyllabus());
                    gradeDetails.add(gradeDetail);
                }
                if (!gradeDetails.isEmpty()){
                    grade.setDetails(gradeDetails);
                }
                grade.setApproveBy(username);
                grade.setApproveAt(DateUtil.now());
                break;
            case REJECTED: // rejected
                grade.setStatusEnum(GradeStatus.REJECTED);
                grade.setApproveBy(username);
                grade.setApproveAt(DateUtil.now());
                break;
            default:
                throw new BadRequestException(messageUtil.getMessage(MessageConstants.STATUS_INVALID));
        }
        gradeRepository.save(grade);
    }

    @Override
    public List<Grade> findByStatus(int status) {
        return gradeRepository.findByStatus(status);
    }

    @Override
    public Page<Grade> findByStatus(int status, String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return gradeRepository.findByStatusAndSearch(status, search, pageable);
    }
    @Override
    public Grade getGradeById(Long gradeId) {
        return gradeRepository.findById(gradeId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Grade với ID: " + gradeId));
    }

    private String getXepLoai(double score) {
        if (score >= 9.0) return "Xuất sắc";
        if (score >= 8.0) return "Giỏi";
        if (score >= 7.0) return "Khá";
        if (score >= 6.0) return "TB Khá";
        if (score >= 5.0) return "Trung bình";
        return "Yếu/Kém";
    }
}