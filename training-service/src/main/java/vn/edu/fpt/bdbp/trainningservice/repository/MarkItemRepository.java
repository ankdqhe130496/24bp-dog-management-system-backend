package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkItem;

import java.util.List;

@Repository
public interface MarkItemRepository extends JpaRepository<MarkItem, Integer> {
    List <MarkItem>  findByGradeReportId(Integer gradeReportId);
}
