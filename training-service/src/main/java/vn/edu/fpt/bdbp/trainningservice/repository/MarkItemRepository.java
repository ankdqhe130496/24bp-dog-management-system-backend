package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkItem;

import java.util.List;

@Repository
public interface MarkItemRepository extends JpaRepository<MarkItem, Integer> {
    List<MarkItem> findAllByIsActiveTrue();

    List<MarkItem> findByGradeReportIdAndIsActiveTrue(Integer gradeReportId);

    List<MarkItem> findByMarkTypeIdAndIsActiveTrue(Integer markTypeId);
}
