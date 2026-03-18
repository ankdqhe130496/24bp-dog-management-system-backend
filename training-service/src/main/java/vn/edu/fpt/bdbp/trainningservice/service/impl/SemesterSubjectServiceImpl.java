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

    @Transactional
    public void addBatch(SemesterSubjectBatchRequest request) {

        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new RuntimeException("Semester not found"));

        for (SemesterSubjectItemRequest item : request.getItems()) {

            Subject subject = subjectRepository.findById(item.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found"));

            Major major = null;

            if (subject.isCommon()) {
                // môn chung → không cần major
                major = null;
            } else {
                if (item.getMajorId() == null) {
                    throw new RuntimeException("Major is required for non-common subject");
                }

                major = majorRepository.findById(item.getMajorId())
                        .orElseThrow(() -> new RuntimeException("Major not found"));
            }

            boolean exists = semesterSubjectRepository
                    .existsBySemesterIdAndSubjectIdAndMajorId(
                            semester.getId(),
                            subject.getId(),
                            major != null ? major.getId() : null
                    );

            if (exists) {
                continue; // hoặc throw nếu bạn thích strict
            }

            SemesterSubject entity = new SemesterSubject();
            entity.setSemester(semester);
            entity.setSubject(subject);
            entity.setMajor(major);

            semesterSubjectRepository.save(entity);
        }
    }
}