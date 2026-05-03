package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.SemesterSubject;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;

import java.util.List;
import java.util.Optional;

@Repository
public interface SemesterSubjectRepository extends JpaRepository<SemesterSubject, Long> {

    boolean existsBySemesterIdAndSubjectIdAndMajorId(
            Long semesterId,
            Long subjectId,
            Long majorId
    );

    @Query("SELECT DISTINCT ss.major FROM SemesterSubject ss WHERE ss.semester.id = :semesterId AND ss.major IS NOT NULL")
    List<Major> findMajorsBySemesterId(@Param("semesterId") Long semesterId);

    @Query("SELECT DISTINCT ss.subject FROM SemesterSubject ss WHERE ss.semester.id = :semesterId AND ss.subject IS NOT NULL")
    List<Subject> findSubjectsBySemesterId(@Param("semesterId") Long semesterId);

    boolean existsBySemesterIdAndMajorId(Long semesterId, Long majorId);

    void deleteBySemesterIdAndMajorIdAndSubjectIdIsNull(Long semesterId, Long majorId);

    List<SemesterSubject> findBySemesterIdAndMajorIdAndSubjectIsNotNull(Long semesterId, Long majorId);

    List<SemesterSubject> findBySemesterIdAndMajorIsNullAndSubjectIsNotNull(Long semesterId);

    @Query("""
        SELECT s FROM SemesterSubject s
        WHERE s.semester.id = :semesterId
        AND s.subject IS NOT NULL
        AND (s.major.id = :majorId OR s.major IS NULL)
    """)
    List<SemesterSubject> findBySemesterAndMajorOrDefault(
            @Param("semesterId") Long semesterId,
            @Param("majorId") Long majorId
    );

    @Query("""
        SELECT DISTINCT s FROM SemesterSubject s
        WHERE s.semester.id = :semesterId
          AND s.subject IS NOT NULL
          AND (s.major.id = :majorId OR s.major IS NULL)
    """)
    Page<SemesterSubject> findBySemesterAndMajorOrDefault(
            @Param("semesterId") Long semesterId,
            @Param("majorId") Long majorId,
            Pageable pageable
    );

    Optional<SemesterSubject> findBySemesterIdAndSubjectId(Long semesterId, Long subjectId);

    Optional<SemesterSubject> findBySemesterIdAndSubjectIdAndMajorId(Long semesterId, Long subjectId, Long majorId);

    List<SemesterSubject> findBySemesterIdAndSubjectIsNotNull(Long semesterId);

    Page<SemesterSubject> findBySemesterIdAndSubjectIsNotNull(Long semesterId, Pageable pageable);

    boolean existsBySemesterIdAndSubjectId(Long semesterId, Long subjectId);

    void deleteBySemesterIdAndMajorId(Long semesterId, Long majorId);

    void deleteBySemesterIdAndMajorIsNull(Long semesterId);
}