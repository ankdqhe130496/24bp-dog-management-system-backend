package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.edu.fpt.bdbp.trainningservice.entity.ClassEntity;

import java.util.List;
import java.util.Optional;

public interface ClassRepository extends JpaRepository<ClassEntity, Long> {

    boolean existsByClassCodeAndSemesterId(String classCode, Long semesterId);

    List<ClassEntity> findBySemesterIdAndMajorId(Long semesterId, Long majorId);

    Page<ClassEntity> findBySemesterIdAndMajorId(Long semesterId, Long majorId, Pageable pageable);

    @Query("SELECT c FROM ClassEntity c WHERE c.semester.id = :semesterId " +
            "AND (c.major.id = :majorId OR c.major IS NULL)")
    List<ClassEntity> findBySemesterIdAndMajorIdOrCommon(@Param("semesterId") Long semesterId,
                                                   @Param("majorId") Long majorId);

    Optional<ClassEntity> findByClassCode(String classCode);
    List<ClassEntity> findBySemesterId(Long semesterId);



}