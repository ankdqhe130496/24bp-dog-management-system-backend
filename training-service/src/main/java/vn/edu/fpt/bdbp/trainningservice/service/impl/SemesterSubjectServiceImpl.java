package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterSubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterSubjectService;

@Service
@RequiredArgsConstructor
public class SemesterSubjectServiceImpl implements SemesterSubjectService {

    private final SemesterSubjectRepository repository;
    private final SemesterRepository semesterRepository;
    private final SubjectRepository subjectRepository;
    private final MajorRepository majorRepository;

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
}