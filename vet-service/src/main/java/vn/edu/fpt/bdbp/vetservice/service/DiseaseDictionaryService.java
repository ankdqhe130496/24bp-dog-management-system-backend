package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.DiseaseDictionary;
import vn.edu.fpt.bdbp.vetservice.repository.DiseaseDictionaryRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DiseaseDictionaryService {
    private final DiseaseDictionaryRepository repository;

    @Transactional
    public DiseaseDictionary create(DiseaseDictionary disease) {
        if (disease.getCreatedAt() == null) {
            disease.setCreatedAt(LocalDateTime.now());
        }
        return repository.save(disease);
    }

    public List<DiseaseDictionary> getAll() {
        return repository.findAll(); // Trả về trực tiếp Entity
    }

    public DiseaseDictionary getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh lý ID: " + id));
    }

    @Transactional
    public DiseaseDictionary update(Integer id, DiseaseDictionary updated) {
        DiseaseDictionary d = getById(id);
        d.setDiseaseName(updated.getDiseaseName());
        d.setCategory(updated.getCategory());
        d.setCauses(updated.getCauses());
        d.setSymptoms(updated.getSymptoms());
        d.setPrevention(updated.getPrevention());
        d.setTreatmentProtocol(updated.getTreatmentProtocol());
        return repository.save(d);
    }
}