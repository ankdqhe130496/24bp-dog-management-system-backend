package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class SemesterSubjectServiceImpl implements SemesterSubjectService {

    private static final Logger log = LoggerFactory.getLogger(SemesterSubjectServiceImpl.class);
    private final SemesterSubjectRepository repository;
    private final SemesterRepository semesterRepository;
    private final SubjectRepository subjectRepository;
    private final MajorRepository majorRepository;
    private final SemesterSubjectRepository semesterSubjectRepository;
    private final SyllabusRepository syllabusRepository;
    private final MajorSubjectTemplateRepository majorTemplateRepository;

    @Override
    public SemesterSubject create(Long semesterId, Long subjectId, Long majorId) {

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException("Semester không tồn tại"));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new BadRequestException("Subject không tồn tại"));

        Major major = null;
        if (majorId != null) {
            major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new BadRequestException("Major không tồn tại"));
        }

        SemesterSubject ss = new SemesterSubject();
        ss.setSemester(semester);
        ss.setSubject(subject);
        ss.setMajor(major);

        return repository.save(ss);
    }

    @Override
    public List<Major> getMajorsBySemesterId(Long semesterId) {
        return semesterSubjectRepository.findMajorsBySemesterId(semesterId);
    }

    @Override
    public List<SemesterSubject> getSubjectsBySemesterId(Long semesterId) {
        return semesterSubjectRepository.findBySemesterIdAndSubjectIsNotNull(semesterId);
    }

    @Override
    public Page<SemesterSubject> getSubjectsBySemesterId(Long semesterId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return semesterSubjectRepository.findBySemesterIdAndSubjectIsNotNull(semesterId, pageable);
    }

    @Override
    @Transactional
    public void addMajorsToSemester(Long semesterId, List<Long> majorIds) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException("Semester not found"));

        for (Long majorId : majorIds) {
            Major major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new BadRequestException("Major not found"));

            boolean exists = semesterSubjectRepository.existsBySemesterIdAndMajorId(semesterId, majorId);
            if (!exists) {
                SemesterSubject ss = new SemesterSubject();
                ss.setSemester(semester);
                ss.setMajor(major);
                ss.setSubject(null); // đánh dấu major tồn tại
                semesterSubjectRepository.save(ss);
            }
        }
    }

    @Override
    @Transactional
    public void addSubjectsToMajor(Long semesterId, Long majorId, List<SubjectRequest> subjects) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException("Semester not found"));
        Major major = null;
        if(majorId != null){
            major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new BadRequestException("Major not found"));
            boolean majorExists = semesterSubjectRepository.existsBySemesterIdAndMajorId(semesterId, majorId);
            if (!majorExists) {
                throw new BadRequestException("Major chưa tồn tại trong kỳ");
            }
        }

        for (SubjectRequest request : subjects) {
            Subject subject = subjectRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
            SemesterSubject ss = semesterSubjectRepository
                    .findBySemesterIdAndSubjectId(semesterId, subject.getId())
                    .orElse(new SemesterSubject()); // Nếu chưa có thì mới tạo mới

            ss.setSemester(semester);
            ss.setMajor(major);
            ss.setSubject(subject);
            ss.setWeight(request.getWeight());

            if(request.getSyllabusId() != null){
                Syllabus syllabus = syllabusRepository.findById(request.getSyllabusId()).orElse(null);
                ss.setSyllabus(syllabus);
            }
            semesterSubjectRepository.save(ss);
        }

        // --- PHẦN 2: CẬP NHẬT KHUNG MẪU (DETAIL) ---
        if (majorId != null) {
            // 1. XÓA SẠCH KHUNG CŨ của đúng chuyên ngành này
            majorTemplateRepository.deleteByMajorId(majorId);

            // 2. GHI ĐÈ KHUNG MỚI (Lấy từ danh sách vừa update ở học kỳ)
            for (SubjectRequest req : subjects) {
                Subject s = subjectRepository.findById(req.getId()).orElse(null);
                Major m = majorRepository.findById(majorId).orElse(null);
                if (s != null && m != null) {
                    MajorSubjectTemplate newTemplate = new MajorSubjectTemplate();
                    newTemplate.setMajor(m);
                    newTemplate.setSubject(s);
                    newTemplate.setWeight(req.getWeight());
                    majorTemplateRepository.save(newTemplate);
                }
            }
        }

        // xóa record subject = null
        semesterSubjectRepository.deleteBySemesterIdAndMajorIdAndSubjectIdIsNull(semesterId, majorId);
    }

    @Override
    public List<SemesterSubject> getSubjectsIncludingCommon(Long semesterId, Long majorId) {
        // Môn của major
        List<SemesterSubject> majorSubjects = semesterSubjectRepository
                .findBySemesterIdAndMajorIdAndSubjectIsNotNull(semesterId, majorId);

        // Môn chung của kỳ
        List<SemesterSubject> commonSubjects = semesterSubjectRepository
                .findBySemesterIdAndMajorIsNullAndSubjectIsNotNull(semesterId);

        // Gộp 2 list
        return Stream.concat(
                        commonSubjects.stream(),
                        majorSubjects.stream()
                )
                .filter(s -> s.getSubject() != null)
                .distinct()
                .toList();
    }

    @Override
    public Page<SemesterSubject> getSubjectsIncludingCommon(
            Long semesterId, Long majorId, int page, int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        return semesterSubjectRepository
                .findBySemesterAndMajorOrDefault(semesterId, majorId, pageable);
    }

    @Override
    public void assignSyllabus(Long semesterId, Long subjectId, Long syllabusId) {
        SemesterSubject semesterSubject = semesterSubjectRepository.findBySemesterIdAndSubjectId(semesterId, subjectId)
                .orElseThrow(() -> new BadRequestException("subject không tồn tại"));
        Syllabus syllabus = syllabusRepository.findById(syllabusId)
                .orElseThrow(() -> new BadRequestException("Syllabus không tồn tại"));
        semesterSubject.setSyllabus(syllabus);
        semesterSubjectRepository.save(semesterSubject);
    }

    @Override
    public List<SyllabusComponent> getSyllabusesBySemesterAndSubject(Long semesterId, Long subjectId) {
        SemesterSubject semesterSubject = semesterSubjectRepository.findBySemesterIdAndSubjectId(semesterId, subjectId)
                .orElseThrow(() -> new BadRequestException("subject không tồn tại"));
        if(semesterSubject.getSyllabus() == null){
            throw new BadRequestException("Chưa có giáo trình");
        }
        return semesterSubject.getSyllabus().getSyllabusComponents();
    }
}