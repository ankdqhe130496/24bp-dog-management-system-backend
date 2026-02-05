package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.util.List;
/**
 * CREATE BY:
 * CREATE DATE:
 * UPDATE BY:
 * UPDATE DATE:
 */
@Service
@RequiredArgsConstructor
public class DrugService {

    private final DrugRepository repository;

    /**
     *
     * @param drug
     * @return
     */
    public Drug create(Drug drug) {
        if (repository.existsByCode(drug.getCode())) {
            throw new RuntimeException("Drug code already exists");
        }
        return repository.save(drug);
    }

    /**
     *
     * @return
     */
    public List<Drug> getAll() {
        return repository.findAll();
    }

    /**
     *
     * @param id
     * @return
     */
    public Drug getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drug not found"));
    }

    /**
     *
     * @param code
     * @return
     */
    public Drug getByCode(String code) {
        return repository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Drug not found"));
    }

    /**
     *
     * @param id
     * @param updated
     * @return
     */
    public Drug update(Integer id, Drug updated) {
        Drug drug = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drug not found"));

        drug.setName(updated.getName());
        drug.setQuantity(updated.getQuantity());

        return repository.save(drug);
    }

    /**
     *
     * @param id
     */
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Drug not found");
        }
        repository.deleteById(id);
    }
    public List<Drug> search(String keyword) {
        return repository.findAll().stream()
                .filter(d ->
                        d.getCode().toLowerCase().contains(keyword.toLowerCase()) ||
                                d.getName().toLowerCase().contains(keyword.toLowerCase())
                )
                .toList();
    }

}
