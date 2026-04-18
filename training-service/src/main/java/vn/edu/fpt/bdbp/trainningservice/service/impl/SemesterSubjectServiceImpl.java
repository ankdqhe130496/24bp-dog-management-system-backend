package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.*;
import vn.edu.fpt.bdbp.trainningservice.repository.*;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
@Slf4j
public class SemesterSubjectServiceImpl implements SemesterSubjectService {

    private final SemesterSubjectRepository repository;
    private final SemesterRepository semesterRepository;
    private final SubjectRepository subjectRepository;
    private final MajorRepository majorRepository;
    private final SemesterSubjectRepository semesterSubjectRepository;
    private final SyllabusRepository syllabusRepository;
    private final MajorSubjectTemplateRepository majorTemplateRepository; // Nhớ khai báo thêm cái này
    private final MessageUtil messageUtil;

    @Override
    public SemesterSubject create(Long semesterId, Long subjectId, Long majorId) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));
        Major major = null;
        if (majorId != null) {
            major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.MAJOR_NOT_EXIST)));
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
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));

        for (Long majorId : majorIds) {
            Major major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.MAJOR_NOT_EXIST)));

            boolean exists = semesterSubjectRepository.existsBySemesterIdAndMajorId(semesterId, majorId);
            if (!exists) {
                SemesterSubject ss = new SemesterSubject();
                ss.setSemester(semester);
                ss.setMajor(major);
                ss.setSubject(null);
                semesterSubjectRepository.save(ss);
            }
        }
    }

    @Override
    @Transactional
    public void addSubjectsToMajor(Long semesterId, Long majorId, List<SubjectRequest> subjects) {
        // 1. Kiểm tra Semester & Major
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));
        Major major = null;
        if(majorId != null){
            major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.MAJOR_NOT_EXIST)));
            boolean majorExists = semesterSubjectRepository.existsBySemesterIdAndMajorId(semesterId, majorId);
            if (!majorExists) {
                throw new BadRequestException(messageUtil.getMessage(MessageConstants.MAJOR_NOT_EXIST));
            }
        }

        // 2. Logic cập nhật/thêm mới SemesterSubject (Giữ logic cũ của Học)
        for (SubjectRequest request : subjects) {
            Subject subject = subjectRepository.findById(request.getId())
                    .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));

            // Tìm bản ghi cũ để update, nếu không có mới new
            SemesterSubject ss = semesterSubjectRepository
                    .findBySemesterIdAndSubjectId(semesterId, subject.getId())
                    .orElse(new SemesterSubject());

            ss.setSemester(semester);
            ss.setMajor(major);
            ss.setSubject(subject);
            ss.setWeight(request.getWeight());

            if(request.getSyllabusId() != null){
                Syllabus syllabus = syllabusRepository.findById(request.getSyllabusId())
                        .orElseThrow(() -> new RuntimeException(messageUtil.getMessage(MessageConstants.SYLLABUS_NOT_EXIST)));
                ss.setSyllabus(syllabus);
            }
            semesterSubjectRepository.save(ss);
        }

        // 3. Cập nhật Khung mẫu (Template)
        if (majorId != null) {
            majorTemplateRepository.deleteByMajorId(majorId);
            for (SubjectRequest req : subjects) {
                Subject s = subjectRepository.findById(req.getId()).orElse(null);
                if (s != null) {
                    MajorSubjectTemplate newTemplate = new MajorSubjectTemplate();
                    newTemplate.setMajor(major);
                    newTemplate.setSubject(s);
                    newTemplate.setWeight(req.getWeight());
                    majorTemplateRepository.save(newTemplate);
                }
            }
        }

        // Xóa record placeholder (subject = null)
        if (majorId != null) {
            semesterSubjectRepository.deleteBySemesterIdAndMajorIdAndSubjectIdIsNull(semesterId, majorId);
        }
    }

    @Override
    public List<SemesterSubject> getSubjectsIncludingCommon(Long semesterId, Long majorId) {
        List<SemesterSubject> majorSubjects = semesterSubjectRepository
                .findBySemesterIdAndMajorIdAndSubjectIsNotNull(semesterId, majorId);
        List<SemesterSubject> commonSubjects = semesterSubjectRepository
                .findBySemesterIdAndMajorIsNullAndSubjectIsNotNull(semesterId);
        return Stream.concat(commonSubjects.stream(), majorSubjects.stream())
                .filter(s -> s.getSubject() != null)
                .distinct()
                .toList();
    }

    @Override
    public Page<SemesterSubject> getSubjectsIncludingCommon(Long semesterId, Long majorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return semesterSubjectRepository.findBySemesterAndMajorOrDefault(semesterId, majorId, pageable);
    }

    @Override
    public void assignSyllabus(Long semesterId, Long subjectId, Long syllabusId) {
        SemesterSubject semesterSubject = semesterSubjectRepository.findBySemesterIdAndSubjectId(semesterId, subjectId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));
        Syllabus syllabus = syllabusRepository.findById(syllabusId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SYLLABUS_NOT_EXIST)));
        semesterSubject.setSyllabus(syllabus);
        semesterSubjectRepository.save(semesterSubject);
    }

    @Override
    public List<SyllabusComponent> getSyllabusesBySemesterAndSubject(Long semesterId, Long subjectId) {
        SemesterSubject semesterSubject = semesterSubjectRepository.findBySemesterIdAndSubjectId(semesterId, subjectId)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));
        if(semesterSubject.getSyllabus() == null){
            throw new BadRequestException(messageUtil.getMessage(MessageConstants.SYLLABUS_NOT_EXIST));
        }
        return semesterSubject.getSyllabus().getSyllabusComponents();
    }
}