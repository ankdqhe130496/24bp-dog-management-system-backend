package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterSubjectBatchRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterSubjectItemRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterSubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class SemesterSubjectServiceImpl implements SemesterSubjectService {

    private final SemesterSubjectRepository repository;
    private final SemesterRepository semesterRepository;
    private final SubjectRepository subjectRepository;
    private final MajorRepository majorRepository;
    private final SemesterSubjectRepository semesterSubjectRepository;

    @Override
    public SemesterSubject create(Long semesterId, Long subjectId, Long majorId) {

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new NotFoundException("Semester không tồn tại"));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new NotFoundException("Subject không tồn tại"));

        Major major = null;
        if (majorId != null) {
            major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new NotFoundException("Major không tồn tại"));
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
    public List<Subject> getSubjectsBySemesterId(Long semesterId) {
        return semesterSubjectRepository.findSubjectsBySemesterId(semesterId);
    }

    @Override
    @Transactional
    public void addMajorsToSemester(Long semesterId, List<Long> majorIds) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new RuntimeException("Semester not found"));

        for (Long majorId : majorIds) {
            Major major = majorRepository.findById(majorId)
                    .orElseThrow(() -> new RuntimeException("Major not found"));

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
    public void addSubjectsToMajor(Long semesterId, Long majorId, List<Long> subjectIds) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new RuntimeException("Semester not found"));
        Major major = majorRepository.findById(majorId)
                .orElseThrow(() -> new RuntimeException("Major not found"));

        boolean majorExists = semesterSubjectRepository.existsBySemesterIdAndMajorId(semesterId, majorId);
        if (!majorExists) {
            throw new RuntimeException("Major chưa tồn tại trong kỳ");
        }

        for (Long subjectId : subjectIds) {
            Subject subject = subjectRepository.findById(subjectId)
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
            SemesterSubject ss = new SemesterSubject();
            ss.setSemester(semester);
            ss.setMajor(major);
            ss.setSubject(subject);
            semesterSubjectRepository.save(ss);
        }

        // xóa record subject = null
        semesterSubjectRepository.deleteBySemesterIdAndMajorIdAndSubjectIdIsNull(semesterId, majorId);
    }


    @Override
    public List<Subject> getSubjectsByMajor(Long semesterId, Long majorId) {
        List<SemesterSubject> semesterSubjects = semesterSubjectRepository
                .findBySemesterIdAndMajorIdAndSubjectIsNotNull(semesterId, majorId);

        return semesterSubjects.stream()
                .map(SemesterSubject::getSubject)
                .toList();
    }

    @Override
    @Transactional
    public void addCommonSubjectsToSemester(Long semesterId, List<Long> subjectIds) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new RuntimeException("Semester not found"));

        for (Long subjectId : subjectIds) {
            Subject subject = subjectRepository.findById(subjectId)
                    .orElseThrow(() -> new RuntimeException("Subject not found"));

            SemesterSubject ss = new SemesterSubject();
            ss.setSemester(semester);
            ss.setMajor(null); // môn chung
            ss.setSubject(subject);

            semesterSubjectRepository.save(ss);
        }
    }

    @Override
    public List<Subject> getSubjectsIncludingCommon(Long semesterId, Long majorId) {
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
                .map(SemesterSubject::getSubject)
                .distinct()
                .toList();
    }
}