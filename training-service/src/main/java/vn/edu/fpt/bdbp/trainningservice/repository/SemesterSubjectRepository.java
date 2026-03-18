package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;

@Repository
public interface SemesterSubjectRepository extends JpaRepository<SemesterSubject, Long> {
    boolean existsBySemesterIdAndSubjectIdAndMajorId(
            Long semesterId,
            Long subjectId,
            Long majorId
    );
}