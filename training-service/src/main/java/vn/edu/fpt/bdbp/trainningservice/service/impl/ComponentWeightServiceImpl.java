package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.entity.ComponentWeight;
import vn.edu.fpt.bdbp.trainningservice.entity.ScoreComponent;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.repository.ComponentWeightRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.ScoreComponentRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.service.ComponentWeightService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComponentWeightServiceImpl implements ComponentWeightService {

    private final ComponentWeightRepository repository;
    private final SemesterRepository semesterRepository;
    private final ScoreComponentRepository componentRepository;

    @Override
    public ComponentWeight create(Long semesterId, Long componentId, Double weight) {

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new NotFoundException("Semester không tồn tại"));

        ScoreComponent component = componentRepository.findById(componentId)
                .orElseThrow(() -> new NotFoundException("Component không tồn tại"));

        ComponentWeight w = new ComponentWeight();
        w.setSemester(semester);
        w.setComponent(component);
        w.setWeight(weight);

        return repository.save(w);
    }

    @Override
    public List<ComponentWeight> getBySemester(Long semesterId) {
        return repository.findBySemester_Id(semesterId);
    }
}