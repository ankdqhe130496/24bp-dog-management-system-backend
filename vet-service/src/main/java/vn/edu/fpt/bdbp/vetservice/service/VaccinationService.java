package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VaccinationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccinationService {

    private final VaccinationRepository repository;
    private final DrugRepository drugRepository; // Thêm để kiểm tra và trừ tồn kho vaccine

    @Transactional
    public Vaccination create(Vaccination vaccination) {
        // 1. Kiểm tra mã vaccine và trừ tồn kho
        if (vaccination.getDrugCodeStr() != null) {
            Drug vaccine = drugRepository.findByCode(vaccination.getDrugCodeStr())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy Vaccine có mã: " + vaccination.getDrugCodeStr()));

            if (vaccine.getQuantity() < 1) {
                throw new RuntimeException("Vaccine " + vaccine.getName() + " trong kho đã hết!");
            }

            // Trừ 1 đơn vị vaccine
            vaccine.setQuantity(vaccine.getQuantity() - 1);
            drugRepository.save(vaccine);
        }

        return repository.save(vaccination);
    }

    public List<Vaccination> getAll() {
        return repository.findAll();
    }

    // FE sẽ cần hàm này để hiện lịch sử tiêm trên trang chi tiết con chó
    public List<Vaccination> getByDogCode(String dogCode) {
        return repository.findByDogCodeOrderByVaccinationDateDesc(dogCode);
    }

    public Vaccination getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaccination record not found with id: " + id));
    }

    @Transactional
    public Vaccination update(Integer id, Vaccination updated) {
        Vaccination vaccination = getById(id);

        vaccination.setDogCode(updated.getDogCode());
        vaccination.setVaccinationDate(updated.getVaccinationDate());
        vaccination.setVeterinarian(updated.getVeterinarian());
        vaccination.setTrainer(updated.getTrainer());
        vaccination.setDrugCodeStr(updated.getDrugCodeStr());

        return repository.save(vaccination);
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Vaccination record not found");
        }
        repository.deleteById(id);
    }
}