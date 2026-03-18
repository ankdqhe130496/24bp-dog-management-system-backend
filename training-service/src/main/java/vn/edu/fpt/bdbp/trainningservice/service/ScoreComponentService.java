package vn.edu.fpt.bdbp.trainningservice.service;

import org.springframework.data.domain.Page;
import vn.edu.fpt.bdbp.trainningservice.entity.ScoreComponent;

import java.util.List;

public interface ScoreComponentService {

    ScoreComponent create(String name);

    List<ScoreComponent> getAll();
}
