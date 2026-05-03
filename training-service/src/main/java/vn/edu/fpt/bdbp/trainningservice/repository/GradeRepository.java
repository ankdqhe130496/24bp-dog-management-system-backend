package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    @Query("""
        SELECT g FROM Grade g
        LEFT JOIN FETCH g.details d
        WHERE g.semester.id = :semesterId
          AND (g.major.id = :majorId OR g.major IS NULL)
        """)
    List<Grade> findAllWithDetails(Long semesterId, Long majorId);

    @Query("""
        SELECT g FROM Grade g
        LEFT JOIN FETCH g.details d
        WHERE g.semester.id = :semesterId
          AND (g.major.id = :majorId OR g.major IS NULL)
        """)
    Page<Grade> findAllWithDetails(Long semesterId, Long majorId, Pageable pageable);

    boolean existsByDogCodeAndSemesterIdAndStatus (String dogCode, Long semesterId, int status);
    List<Grade> findByDogCodeInAndSemesterId(List<String> dogCodes, Long semesterId);
    List<Grade> findByDogCodeInAndSemesterIdAndStatus(List<String> dogCodes, Long semesterId, int status);
    List<Grade> findByStatus(int status);
    Page<Grade> findByStatus(int status, Pageable pageable);
    @Query("""
    SELECT g FROM Grade g 
    WHERE g.status = :status 
    AND (:search IS NULL OR :search = '' 
        OR LOWER(g.dogCode) LIKE LOWER(CONCAT('%', :search, '%')) 
        OR LOWER(g.dogName) LIKE LOWER(CONCAT('%', :search, '%')))
    """)
    Page<Grade> findByStatusAndSearch(
            @Param("status") int status,
            @Param("search") String search,
            Pageable pageable
    );
    @Query("SELECT g FROM Grade g WHERE g.status = :status " +
            "AND (:search IS NULL OR g.dogCode LIKE %:search% OR g.dogName LIKE %:search%) " +
            "AND (:semesterId IS NULL OR g.semester.id = :semesterId) " +
            "AND (:majorId IS NULL OR g.major.id = :majorId)")
    Page<Grade> findWithFilter(
            @Param("status") int status,
            @Param("search") String search,
            @Param("semesterId") Long semesterId,
            @Param("majorId") Long majorId,
            Pageable pageable
    );

    @Query("SELECT g FROM Grade g WHERE (:status IS NULL OR g.status = :status) AND (:search IS NULL OR :search = '' OR LOWER(g.dogCode) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(g.dogName) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Grade> findRequestsWithFilter(@Param("status") Integer status, @Param("search") String search, Pageable pageable);
}