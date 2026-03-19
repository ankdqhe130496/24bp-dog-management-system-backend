package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.dto.*;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository repository;

    /**
     * Tạo mới bệnh án (Trả về Entity gốc hoặc DTO tùy nhu cầu, ở đây giữ Entity theo form cũ)
     */
    @Transactional
    public MedicalRecord create(MedicalRecord medicalRecord) {
        if (repository.existsByCode(medicalRecord.getCode())) {
            throw new RuntimeException("Mã bệnh án đã tồn tại: " + medicalRecord.getCode());
        }
        if (medicalRecord.getCreatedAt() == null) {
            medicalRecord.setCreatedAt(LocalDateTime.now());
        }
        return repository.save(medicalRecord);
    }

    /**
     * Lấy danh sách bệnh án (Trả về List DTO để FE hiển thị thống nhất)
     */
    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getAll() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Lấy chi tiết theo ID (Dùng cho trang CaseDetail)
     */
    @Transactional(readOnly = true)
    public MedicalRecordResponse getById(Integer id) {
        MedicalRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh án ID: " + id));
        return mapToResponse(record);
    }

    @Transactional(readOnly = true)
    public MedicalRecordResponse getByCode(String code) {
        MedicalRecord record = repository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh án mã: " + code));
        return mapToResponse(record);
    }

    @Transactional(readOnly = true)
    public MedicalRecordResponse getByDogCode(String dogCode) {
        MedicalRecord record = repository.findByDogCode(dogCode)
                .orElseThrow(() -> new RuntimeException("Chó có mã " + dogCode + " chưa có hồ sơ bệnh án."));
        return mapToResponse(record);
    }

    @Transactional
    public MedicalRecordResponse update(Integer id, MedicalRecord updated) {
        MedicalRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh án ID: " + id));

        record.setCode(updated.getCode());
        record.setDogCode(updated.getDogCode());

        if (updated.getCurrentHealthStatus() != null) {
            record.setCurrentHealthStatus(updated.getCurrentHealthStatus());
        }

        if (updated.getLastVisitDate() != null) {
            record.setLastVisitDate(updated.getLastVisitDate());
        }

        return mapToResponse(repository.save(record));
    }

    /**
     * Tìm kiếm bệnh án
     */
    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAll();

        return repository.findAll().stream()
                .filter(r -> r.getCode().toLowerCase().contains(keyword.toLowerCase()) ||
                        r.getDogCode().toLowerCase().contains(keyword.toLowerCase()))
                .map(this::mapToResponse)
                .toList();
    }


    private MedicalRecordResponse mapToResponse(MedicalRecord record) {
        // 1. Map List Visits
        List<VisitResponse> visitResponses = record.getVisits() != null ? record.getVisits().stream().map(v -> {

            // 2. Map List Prescriptions trong mỗi Visit
            List<PrescriptionRecordResponse> pResponses = v.getPrescriptions() != null ? v.getPrescriptions().stream().map(p ->
                    PrescriptionRecordResponse.builder()
                            .id(p.getId())
                            .drugCode(p.getDrugCode())
                            // Lấy thông tin từ quan hệ Drug (quan trọng để có Name và Unit)
                            .drugName(p.getDrug() != null ? p.getDrug().getName() : "Không xác định")
                            .unit(p.getDrug() != null ? p.getDrug().getUnit() : "")
                            .quantity(p.getQuantity())
                            .build()
            ).collect(Collectors.toList()) : List.of();

            return VisitResponse.builder()
                    .id(v.getId())
                    .medicalRecordId(record.getId())
                    .visitDate(v.getVisitDate())
                    .veterinarianName(v.getVeterinarian()) // Map từ veterinarian (Entity)
                    .diseaseName(v.getDiseaseName())
                    .symptoms(v.getSymptoms())
                    .note(v.getNote())
                    .prescriptions(pResponses)
                    .build();
        }).collect(Collectors.toList()) : List.of();

        // 3. Đóng gói vào MedicalRecordResponse
        return MedicalRecordResponse.builder()
                .id(record.getId())
                .code(record.getCode())
                .dogCode(record.getDogCode())
                .currentHealthStatus(HealthStatus.valueOf(record.getCurrentHealthStatus()))
                .lastVisitDate(record.getLastVisitDate())
                .visits(visitResponses)
                .build();
    }
    @Transactional
    public void updateStatus(Integer id, String newStatus) {
        MedicalRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ số: " + id));
        record.setCurrentHealthStatus(newStatus);
        repository.save(record);
    }

}