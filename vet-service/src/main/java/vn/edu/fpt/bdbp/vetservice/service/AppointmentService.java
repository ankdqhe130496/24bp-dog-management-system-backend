package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.fpt.bdbp.vetservice.dto.AppointmentRequest;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j // Dùng log thay cho System.err
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    // --- 1. LẤY TẤT CẢ (READ ALL) ---
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // --- 2. LẤY CHI TIẾT (READ ONE) ---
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

        // Bắn tin nhắn tạo mới sang Kafka
        sendNotification("📅 Lịch khám mới",
                "Bé " + request.getDogCode() + " có lịch hẹn vào lúc " + request.getTime());

        return "Đặt lịch thành công cho mã chó: " + request.getDogCode();
    }

    // --- 4. CẬP NHẬT TRẠNG THÁI (UPDATE STATUS) ---
    @Transactional
    public Appointment updateStatus(Long id, AppointmentStatus newStatus) {
        Appointment appointment = getAppointmentById(id);
        AppointmentStatus oldStatus = appointment.getStatus();

        appointment.setStatus(newStatus);
        Appointment updated = appointmentRepository.save(appointment);

        // Bắn tin nhắn cập nhật sang Kafka
        sendNotification("🔄 Cập nhật lịch khám",
                "Lịch khám của bé " + appointment.getMedicalRecord().getDogCode() +
                        " đã chuyển từ " + oldStatus + " sang " + newStatus);

        return updated;
    }

    // --- 5. XÓA (DELETE) ---
    @Transactional
    public void deleteAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        appointmentRepository.delete(appointment);

        log.info("🗑️ Đã xóa lịch hẹn ID: {}", id);
    }

    /**
     * Hàm phụ trợ bắn tin nhắn Kafka
     */
    private void sendNotification(String title, String message) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("title", title);
            payload.put("message", message);
            payload.put("createdAt", LocalDateTime.now());

            kafkaTemplate.send("notification-topic", payload);
            log.info("🚀 Đã bắn tin nhắn Kafka: {}", title);
        } catch (Exception e) {
            log.error("❌ Lỗi gửi Kafka (Hệ thống vẫn hoạt động): {}", e.getMessage());
        }
    }
}