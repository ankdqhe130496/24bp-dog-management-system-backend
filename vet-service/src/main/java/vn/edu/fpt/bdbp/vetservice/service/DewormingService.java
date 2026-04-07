package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.repository.DewormingRepository;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DewormingService {

    private final DewormingRepository repository;
    private final DrugRepository drugRepository;

    // --- TIÊM THÊM 2 SERVICE/REPO NÀY ĐỂ TẠO LỊCH TỰ ĐỘNG ---
    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentService appointmentService;

    @Transactional
    public Deworming create(Deworming deworming) {
        // 1. Logic trừ tồn kho thuốc tẩy giun
        if (deworming.getDrug() != null && deworming.getDrug().getCode() != null) {
            // Tìm thuốc trong DB
            Drug drug = drugRepository.findByCode(deworming.getDrug().getCode())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc: " + deworming.getDrug().getCode()));

            // Trừ kho
            if (drug.getQuantity() < 1) {
                throw new RuntimeException("Thuốc " + drug.getName() + " trong kho đã hết!");
            }
            drug.setQuantity(drug.getQuantity() - 1);
            drugRepository.save(drug);

            // THÊM ĐÚNG DÒNG NÀY: Gán thực thể Drug vừa tìm được vào Deworming
            deworming.setDrug(drug);

        } else {
            // Nên có thêm thông báo lỗi nếu FE quên gửi mã thuốc
            throw new RuntimeException("Mã thuốc tẩy giun không được để trống!");
        }

        // 2. Lưu ngày tạo
        if (deworming.getCreatedAt() == null) {
            deworming.setCreatedAt(LocalDateTime.now());
        }

        // 3. Lưu xuống DB
        Deworming savedDeworming = repository.save(deworming);

        // --- GỌI APPOINTMENT SERVICE ĐỂ TẠO LỊCH TỰ ĐỘNG ---
        if (savedDeworming.getNextDueDate() != null) {
            medicalRecordRepository.findByDogCode(savedDeworming.getDogCode())
                    .ifPresent(record -> appointmentService.createAutoAppointment(
                            record,
                            savedDeworming.getNextDueDate(),
                            "Tẩy ký sinh trùng nhắc lại: " + savedDeworming.getParasiteType(),
                            savedDeworming.getVeterinarian()
                    ));
        }

        return savedDeworming;
    }


    public List<Deworming> getAll() {
        return repository.findAll();
    }


    public List<Deworming> getByDogCode(String dogCode) {
        return repository.findByDogCode(dogCode);
    }


    public Deworming getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bản ghi tẩy ký sinh trùng ID: " + id));
    }

    @Transactional
    public Deworming update(Integer id, Deworming updated) {
        Deworming deworming = getById(id);

        deworming.setDogCode(updated.getDogCode());
        deworming.setDewormingDate(updated.getDewormingDate());
        deworming.setVeterinarian(updated.getVeterinarian());
        deworming.setTrainer(updated.getTrainer());

        // --- BỔ SUNG CÁC TRƯỜNG Y KHOA MỚI ---
        deworming.setParasiteGroup(updated.getParasiteGroup()); // Nội/Ngoại ký sinh
        deworming.setParasiteType(updated.getParasiteType());   // Loại (Giun đũa, Ghẻ...)
        deworming.setNextDueDate(updated.getNextDueDate());     // Lịch nhắc lại
        deworming.setNote(updated.getNote());

        if (updated.getDrug() != null) {
            deworming.setDrug(updated.getDrug());
        }

        Deworming savedDeworming = repository.save(deworming);

        // --- GỌI APPOINTMENT SERVICE ĐỂ TẠO LỊCH TỰ ĐỘNG LÚC CẬP NHẬT ---
        if (savedDeworming.getNextDueDate() != null) {
            medicalRecordRepository.findByDogCode(savedDeworming.getDogCode())
                    .ifPresent(record -> appointmentService.createAutoAppointment(
                            record,
                            savedDeworming.getNextDueDate(),
                            "Tẩy ký sinh trùng nhắc lại: " + savedDeworming.getParasiteType(),
                            savedDeworming.getVeterinarian()
                    ));
        }

        return savedDeworming;
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy bản ghi để xóa");
        }
        repository.deleteById(id);
    }
}