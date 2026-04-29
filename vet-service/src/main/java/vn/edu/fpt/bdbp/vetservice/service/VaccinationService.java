package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VaccinationRepository;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccinationService {

    private final VaccinationRepository repository;
    private final DrugRepository drugRepository;

    // --- TIÊM THÊM 2 SERVICE/REPO NÀY ĐỂ TẠO LỊCH TỰ ĐỘNG ---
    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentService appointmentService;

    @Transactional
    public Vaccination create(Vaccination vaccination) {
        // Lưu ý: Nếu Frontend gửi lên là 'drugCode' thì BE phải lấy đúng biến đó
        // Có thể là vaccination.getDrugCode() hoặc getDrugCodeStr() tùy bạn đặt tên
        if (vaccination.getDrugCodeStr() != null) {
            Drug vaccine = drugRepository.findByCode(vaccination.getDrugCodeStr())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy Vaccine mã: " + vaccination.getDrugCodeStr()));

            if (vaccine.getQuantity() < 1) {
                throw new RuntimeException("Vaccine đã hết kho!");
            }
            vaccine.setQuantity(vaccine.getQuantity() - 1);
            drugRepository.save(vaccine);

            // THÊM ĐÚNG DÒNG NÀY: Gắn lọ thuốc vừa tìm được vào phiếu tiêm!
            vaccination.setDrug(vaccine);

        } else {
            // Nên chặn lỗi ngay từ đây nếu không có mã thuốc
            throw new RuntimeException("Mã vaccine không được để trống!");
        }

        if (vaccination.getCreatedAt() == null) {
            vaccination.setCreatedAt(LocalDateTime.now());
        }

        Vaccination savedVaccination = repository.save(vaccination);

        // --- GỌI APPOINTMENT SERVICE ĐỂ TẠO LỊCH TỰ ĐỘNG ---
        if (savedVaccination.getNextDueDate() != null) {
            medicalRecordRepository.findByDogCode(savedVaccination.getDogCode())
                    .ifPresent(record -> appointmentService.createAutoAppointment(
                            record,
                            savedVaccination.getNextDueDate(),
                            "Tiêm nhắc vaccine: " + savedVaccination.getTargetDisease(),
                            savedVaccination.getVeterinarian()
                    ));
        }

        return savedVaccination;
    }

    public List<Vaccination> getAll() {
        return repository.findAll();
    }

    public List<Vaccination> getByDogCode(String dogCode) {
        return repository.findByDogCodeOrderByVaccinationDateDesc(dogCode);
    }

    public Vaccination getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch sử tiêm ID: " + id));
    }

    @Transactional
    public Vaccination update(Integer id, Vaccination updated) {
        Vaccination vaccination = getById(id);
        vaccination.setDogCode(updated.getDogCode());
        vaccination.setVaccinationDate(updated.getVaccinationDate());
        vaccination.setVeterinarian(updated.getVeterinarian());
        vaccination.setTrainer(updated.getTrainer());
        vaccination.setDrugCodeStr(updated.getDrugCodeStr());
        vaccination.setTargetDisease(updated.getTargetDisease());
        vaccination.setNextDueDate(updated.getNextDueDate());
        vaccination.setNote(updated.getNote());

        Vaccination savedVaccination = repository.save(vaccination);

        // --- GỌI APPOINTMENT SERVICE ĐỂ TẠO LỊCH TỰ ĐỘNG LÚC CẬP NHẬT ---
        if (savedVaccination.getNextDueDate() != null) {
            medicalRecordRepository.findByDogCode(savedVaccination.getDogCode())
                    .ifPresent(record -> appointmentService.createAutoAppointment(
                            record,
                            savedVaccination.getNextDueDate(),
                            "Tiêm nhắc vaccine: " + savedVaccination.getTargetDisease(),
                            savedVaccination.getVeterinarian()
                    ));
        }

        return savedVaccination;
    }
}