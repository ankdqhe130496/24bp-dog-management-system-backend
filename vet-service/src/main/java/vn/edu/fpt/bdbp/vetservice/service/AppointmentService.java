package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.dto.AppointmentRequest;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final NotificationKafkaProducer notificationKafkaProducer; // Đã tiêm chuẩn

    // --- 1. LẤY TẤT CẢ ---
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // --- 2. LẤY CHI TIẾT ---
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch hẹn với ID: " + id));
    }

    // --- 3. TẠO MỚI (CREATE) ---
    @Transactional
    public String createAppointment(AppointmentRequest request) {
        MedicalRecord record = medicalRecordRepository.findByDogCode(request.getDogCode())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ cho chó: " + request.getDogCode()));

        Appointment appointment = Appointment.builder()
                .medicalRecord(record)
                .appointmentTime(request.getTime())
                .reason(request.getReason())
                .veterinarianName(request.getDoctorName())
                .status(AppointmentStatus.SCHEDULED)
                .createdAt(LocalDateTime.now())
                .build();

        appointmentRepository.save(appointment);

        // BẮN KAFKA CHO TẠO MỚI
        try {
            notificationKafkaProducer.sendNotification(
                    "📅 Lịch khám mới",
                    "Bé " + request.getDogCode() + " có lịch hẹn vào lúc " +
                            request.getTime().format(DateTimeFormatter.ofPattern("HH:mm dd/MM")),
                    "APPOINTMENT_CREATE"
            );
            log.info("🚀 Đã gọi Producer gửi thông báo TẠO MỚI cho bé {}", request.getDogCode());
        } catch (Exception e) {
            log.error("❌ Lỗi khi gọi Producer (Tạo mới): {}", e.getMessage());
        }

        return "Đặt lịch thành công cho mã chó: " + request.getDogCode();
    }

    // --- 4. CẬP NHẬT (UPDATE) ---
    @Transactional
    public Appointment update(Long id, AppointmentRequest request) {
        Appointment appointment = getAppointmentById(id);
        StringBuilder changeLog = new StringBuilder();

        if (request.getStatus() != null && !request.getStatus().equals(appointment.getStatus())) {
            changeLog.append("đổi trạng thái sang ").append(getStatusVN(request.getStatus()));
            appointment.setStatus(request.getStatus());
        }

        if (request.getTime() != null && !request.getTime().equals(appointment.getAppointmentTime())) {
            if (changeLog.length() > 0) changeLog.append(" và ");
            changeLog.append("đổi giờ khám sang ").append(request.getTime().format(DateTimeFormatter.ofPattern("HH:mm dd/MM")));
            appointment.setAppointmentTime(request.getTime());
        }

        Appointment updated = appointmentRepository.save(appointment);

        // BẮN KAFKA CHO CẬP NHẬT
        if (changeLog.length() > 0) {
            String message = String.format("Lịch khám của bé %s đã được %s",
                    appointment.getMedicalRecord().getDogCode(), changeLog.toString());

            try {
                notificationKafkaProducer.sendNotification(
                        "Cập nhật lịch khám",
                        message,
                        "APPOINTMENT_UPDATE"
                );
                log.info("🚀 Đã gọi Producer gửi thông báo CẬP NHẬT cho bé {}", appointment.getMedicalRecord().getDogCode());
            } catch (Exception e) {
                log.error("❌ Lỗi khi gọi Producer (Cập nhật): {}", e.getMessage());
            }
        }

        return updated;
    }

    private String getStatusVN(AppointmentStatus status) {
        if (status == null) return "N/A";
        switch(status) {
            case SCHEDULED: return "Chờ khám";
            case COMPLETED: return "Đã khám xong";
            case CANCELLED: return "Hủy khám";
            default: return status.toString();
        }
    }

    // --- 5. XÓA (DELETE) ---
    @Transactional
    public void deleteAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        appointmentRepository.delete(appointment);

        // (Tùy chọn) Bắn thông báo xóa
        notificationKafkaProducer.sendNotification(
                "🗑️ Hủy lịch khám",
                "Lịch khám của bé " + appointment.getMedicalRecord().getDogCode() + " đã bị xóa khỏi hệ thống",
                "APPOINTMENT_DELETE"
        );
        log.info("🗑️ Đã xóa lịch hẹn ID: {}", id);
    }

    // --- 6. TẠO LỊCH HẸN TỰ ĐỘNG TỪ MODULE KHÁC ---
    @Transactional
    public void createAutoAppointment(MedicalRecord record, LocalDate nextDate, String reason, String doctor) {
        if (nextDate == null) return; // Nếu không có lịch hẹn thì bỏ qua

        // Chuyển LocalDate (Ngày) thành LocalDateTime (Ngày + Giờ). Tạm set mặc định 08:30 sáng.
        LocalDateTime appointmentTime = nextDate.atTime(8, 30);

        Appointment appointment = Appointment.builder()
                .medicalRecord(record)
                .appointmentTime(appointmentTime)
                .reason(reason)
                .veterinarianName(doctor)
                .status(AppointmentStatus.SCHEDULED)
                .createdAt(LocalDateTime.now())
                .build();

        appointmentRepository.save(appointment);

        // Bắn Kafka y hệt hàm Create gốc
        try {
            notificationKafkaProducer.sendNotification(
                    "📅 Lịch khám tự động",
                    "Hệ thống vừa ghi nhận lịch " + reason + " cho bé " + record.getDogCode() + " vào ngày " + nextDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    "APPOINTMENT_CREATE"
            );
            log.info("🚀 Đã gọi Producer gửi thông báo TẠO LỊCH TỰ ĐỘNG cho bé {}", record.getDogCode());
        } catch (Exception e) {
            log.error("❌ Lỗi Kafka Auto Create: {}", e.getMessage());
        }
    }
    // --- 7. TẠO LỊCH KHÁM HÀNG LOẠT (CHIẾN DỊCH Y TẾ) ---
    @Transactional
    public String createBulkAppointments(vn.edu.fpt.bdbp.vetservice.dto.BulkAppointmentRequest request) {
        List<Appointment> appointments = new java.util.ArrayList<>();
        LocalDateTime currentSlotTime = request.getStartTime();
        int dogCountInSlot = 0;

        for (String code : request.getDogCodes()) {
            // 1. Kiểm tra/Tạo MedicalRecord (Nếu chó chưa có hồ sơ thì tự động tạo)
            MedicalRecord record = medicalRecordRepository.findByDogCode(code)
                    .orElseGet(() -> {
                        MedicalRecord newRec = new MedicalRecord();
                        newRec.setDogCode(code);
                        newRec.setCode("MR-" + code + "-" + System.currentTimeMillis());
                        newRec.setCurrentHealthStatus("KHỎE_MẠNH");
                        newRec.setCreatedAt(LocalDateTime.now());
                        return medicalRecordRepository.save(newRec); // Lưu luôn để lấy ID
                    });

            // 2. Chia ca tự động
            if (dogCountInSlot >= request.getDogsPerSlot()) {
                currentSlotTime = currentSlotTime.plusMinutes(request.getIntervalMinutes());
                dogCountInSlot = 0; // Reset lại đếm cho ca mới
            }

            // 3. Tạo Lịch khám
            Appointment appt = Appointment.builder()
                    .medicalRecord(record)
                    .appointmentTime(currentSlotTime)
                    .reason(request.getReason())
                    .veterinarianName(request.getDoctorName())
                    .status(AppointmentStatus.SCHEDULED)
                    .createdAt(LocalDateTime.now())
                    .build();

            appointments.add(appt);
            dogCountInSlot++;
        }

        // 4. Lưu một phát hàng loạt xuống DB
        appointmentRepository.saveAll(appointments);

        // 5. Bắn 1 thông báo tổng hợp duy nhất qua Kafka
        try {
            notificationKafkaProducer.sendNotification(
                    "🚨 CHIẾN DỊCH Y TẾ",
                    "Đã lên lịch " + request.getReason() + " cho " + request.getDogCodes().size() + " bé cún.",
                    "BULK_APPOINTMENT_CREATE"
            );
            log.info("🚀 Đã gọi Producer gửi thông báo CHIẾN DỊCH cho {} chó", request.getDogCodes().size());
        } catch (Exception e) {
            log.error("❌ Lỗi Kafka Bulk Create: {}", e.getMessage());
        }

        return "Đã lập lịch thành công cho " + appointments.size() + " con chó.";
    }
}