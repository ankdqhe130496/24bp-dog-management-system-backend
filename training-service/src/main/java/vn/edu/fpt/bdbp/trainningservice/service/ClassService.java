package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.ClassResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.TimetableRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ClassEntity;

import java.util.List;

public interface ClassService {

    ClassEntity createClass(ClassRequest request, String username);

    void assignStudents(Long classId, List<String> dogCodes, String username);

    void transferStudent(String dogCode, Long fromClassId, Long toClassId, String username);

    void addTimetableToClass(Long classId, TimetableRequest request, String username);

    @Transactional
    void addTimetableToClasses(List<Long> classIds, List<TimetableRequest> requests, String username);

    List<ClassResponse> getClassesBySemesterAndMajor(Long semesterId, Long majorId);

    Page<ClassResponse> getClassesBySemesterAndMajor(Long semesterId, Long majorId, int page, int size);

    ClassResponse getById(Long id);

    void deleteClass(Long id);

    List<ClassResponse> getClassesBySemester(Long semesterId);

    void updateClass(Long id, ClassRequest request, String username);
}