package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.DogGradeRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectWithDogsResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Grade;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeDetail;

import java.util.List;

/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
public interface GradeService {
    void createGrades(List<DogGradeRequest> dogs, Long majorId, Long semesterId, String username);
    void addScore(Long gradeId, Long subjectId, Long componentId, Double value);
    Double calculateAverage(Long gradeId, Long subjectId);
    List<Grade> getAllGrades();
    Page<Grade> getAllGrades(Integer status, String search, int page, int size);
    List<GradeDetail> getDetailByGradeId(Long gradeId);
    List<SubjectWithDogsResponse> getSubjectsWithDogs(Long semesterId, Long majorId);
    Page<SubjectWithDogsResponse> getSubjectsWithDogs(Long semesterId, Long majorId, int page, int size);
    void importScore(MultipartFile file, Long componentId, Long semesterId, Long subjectId);
    void updateSatus(Long gradeId, int status, String username);
    List<Grade> findByStatus(int status);
    Page<Grade> findByStatus(int status, String search, int page, int size);
    Grade getGradeById(Long gradeId);
    void updateClass(Long id, ClassRequest request, String username);
    void updateScore(Long scoreId, Double newValue);
    byte[] exportIndividualGrade(Long gradeId);
    byte[] exportMajorGrades(Long semesterId, Long majorId);
    Page<Grade> findByStatus(int status, String search, Long semesterId, Long majorId, int page, int size);
}
