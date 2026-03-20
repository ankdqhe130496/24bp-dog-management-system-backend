package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.CreateComponentWeightRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.ComponentWeight;

import java.util.List;

public interface ComponentWeightService {

    public List<ComponentWeight> createBatch(Long semesterId, List<CreateComponentWeightRequest> requests);

    List<ComponentWeight> getBySemester(Long semesterId);
}