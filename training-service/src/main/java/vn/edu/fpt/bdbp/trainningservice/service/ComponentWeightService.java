package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.ComponentWeight;

import java.util.List;

public interface ComponentWeightService {

    ComponentWeight create(Long semesterId, Long componentId, int weight);

    List<ComponentWeight> getBySemester(Long semesterId);
}