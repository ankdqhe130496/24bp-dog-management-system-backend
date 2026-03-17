package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.ScoreComponent;
import vn.edu.fpt.bdbp.trainningservice.repository.ScoreComponentRepository;
import vn.edu.fpt.bdbp.trainningservice.service.ScoreComponentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScoreComponentServiceImpl implements ScoreComponentService {

    private final ScoreComponentRepository repository;

    @Override
    public ScoreComponent create(String name) {
        ScoreComponent c = new ScoreComponent();
        c.setName(name);
        return repository.save(c);
    }

    @Override
    public List<ScoreComponent> getAll() {
        return repository.findAll();
    }
}