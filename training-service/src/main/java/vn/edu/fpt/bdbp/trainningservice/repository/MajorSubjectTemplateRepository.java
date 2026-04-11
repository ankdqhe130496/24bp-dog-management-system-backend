package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.fpt.bdbp.trainningservice.entity.MajorSubjectTemplate;

import java.util.List;

public interface MajorSubjectTemplateRepository extends JpaRepository<MajorSubjectTemplate, Long> {
    List<MajorSubjectTemplate> findByMajorId(Long majorId);
    void deleteByMajorId(Long majorId);
}
