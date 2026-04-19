package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DogHistoryRepository extends JpaRepository<DogHistory, Long> {
    /** Tìm lịch sử của một con chó theo dogCode, sắp xếp mới nhất lên đầu. */
    List<DogHistory> findByDog_DogCodeOrderByCreatedDateDesc(String dogCode);

    @Query("SELECT h FROM DogHistory h "
            + "WHERE h.dog.dogCode = :dogCode "
            + "AND (:historyType IS NULL OR h.historyType = :historyType) "
            + "AND (:fromTime IS NULL OR h.eventTime >= :fromTime) "
            + "AND (:toTime IS NULL OR h.eventTime <= :toTime) "
            + "AND (:keyword IS NULL OR "
            + "LOWER(COALESCE(h.description, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.changeSummary, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.name, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.gender, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.breedName, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.color, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.coupleDadDogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.coupleMomDogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.unitCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.unitName, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.birthPlace, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.majorCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.majorName, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.caretaker, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.breedingReadiness, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(h.criteriaSnapshot, '')) LIKE LOWER(CONCAT('%', :keyword, '%')))"
            + "ORDER BY h.eventTime DESC, h.id DESC")
    List<DogHistory> search(
            @Param("dogCode") String dogCode,
            @Param("historyType") DogHistoryType historyType,
            @Param("fromTime") LocalDateTime fromTime,
            @Param("toTime") LocalDateTime toTime,
            @Param("keyword") String keyword
    );
}
