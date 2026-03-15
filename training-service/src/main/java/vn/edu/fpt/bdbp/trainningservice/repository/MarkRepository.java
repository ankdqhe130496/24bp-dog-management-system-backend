package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.Mark;
import java.util.List;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Integer> {
    List<Mark> findAllByIsActiveTrue();
    List<Mark> findByScoreItemIdAndIsActiveTrue(Integer scoreItemId);
    List<Mark> findByNoteContainingAndIsActiveTrue(String note);
}