package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.dto.CreateComponentWeightRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ComponentWeight;
import vn.edu.fpt.bdbp.trainningservice.entity.ScoreComponent;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.repository.ComponentWeightRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.ScoreComponentRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.service.ComponentWeightService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ComponentWeightServiceImpl implements ComponentWeightService {

    private final ComponentWeightRepository repository;
    private final SemesterRepository semesterRepository;
    private final ScoreComponentRepository componentRepository;

    @Transactional
    @Override
    public List<ComponentWeight> createBatch(Long semesterId, List<CreateComponentWeightRequest> requests) {

        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new BadRequestException("Semester không tồn tại"));

        List<ComponentWeight> weights = new ArrayList<>();

        for (CreateComponentWeightRequest req : requests) {

            ScoreComponent component = componentRepository.findById(req.getComponentId())
                    .orElseThrow(() -> new BadRequestException("Component không tồn tại"));

            ComponentWeight w = new ComponentWeight();
            w.setSemester(semester);
            w.setComponent(component);
            w.setWeight(req.getWeight());

            weights.add(w);
        }

        return repository.saveAll(weights);
    }

    @Override
    public List<ComponentWeight> getBySemester(Long semesterId) {
        return repository.findBySemester_Id(semesterId);
    }
}