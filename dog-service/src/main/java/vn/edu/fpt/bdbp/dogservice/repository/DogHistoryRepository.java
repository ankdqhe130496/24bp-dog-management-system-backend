package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;

import java.util.List;

@Repository
public interface DogHistoryRepository extends JpaRepository<DogHistory, Long> {
    /** Tìm lịch sử của một con chó theo dogCode, sắp xếp mới nhất lên đầu. */
    List<DogHistory> findByDog_DogCodeOrderByCreatedDateDesc(String dogCode);
}
