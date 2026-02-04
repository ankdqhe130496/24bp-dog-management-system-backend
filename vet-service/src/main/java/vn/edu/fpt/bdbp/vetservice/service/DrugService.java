package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DrugService {

    private final DrugRepository repository;

    // CREATE
    public Drug create(Drug drug) {
        if (repository.existsByDrugCode(drug.getDrugCode())) {
            throw new RuntimeException("Drug code already exists");
        }
        return repository.save(drug);
    }

    // READ ALL
    public List<Drug> getAll() {
        return repository.findAll();
    }

    // READ BY ID
    public Drug getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drug not found"));
    }

    // READ BY CODE
    public Drug getByCode(String code) {
        return repository.findByDrugCode(code)
                .orElseThrow(() -> new RuntimeException("Drug not found"));
    }

    // UPDATE
    public Drug update(Integer id, Drug updated) {
        Drug drug = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drug not found"));

        drug.setDrugName(updated.getDrugName());
        drug.setQuantity(updated.getQuantity());

        return repository.save(drug);
    }

    // DELETE
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Drug not found");
        }
        repository.deleteById(id);
    }
    public List<Drug> search(String keyword) {
        return repository.findAll().stream()
                .filter(d ->
                        d.getDrugCode().toLowerCase().contains(keyword.toLowerCase()) ||
                                d.getDrugName().toLowerCase().contains(keyword.toLowerCase())
                )
                .toList();
    }

}
