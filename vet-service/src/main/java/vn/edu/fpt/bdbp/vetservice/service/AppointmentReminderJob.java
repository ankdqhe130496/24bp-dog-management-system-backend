package vn.edu.fpt.bdbp.vetservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import vn.edu.fpt.bdbp.vetservice.entity.Appointment;
import vn.edu.fpt.bdbp.vetservice.entity.AppointmentStatus;
import vn.edu.fpt.bdbp.vetservice.repository.AppointmentRepository;
import vn.edu.fpt.bdbp.vetservice.service.NotificationKafkaProducer;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class AppointmentReminderJob {

    private final AppointmentRepository appointmentRepository;
    private final NotificationKafkaProducer notificationKafkaProducer;

    // Chạy vào 07:00:00 sáng mỗi ngày
    @Scheduled(cron = "0 0 7 * * ?")
    public void sendReminders() {
        log.info("⏳ [CRON JOB] Đang kiểm tra lịch hẹn sắp tới...");

        // Tìm ngày mục tiêu: Hôm nay + 3 ngày
        LocalDate targetDate = LocalDate.now().plusDays(3);

        // Lấy tất cả lịch khám đang ở trạng thái SCHEDULED (Chờ khám)
        List<Appointment> upcomingAppointments = appointmentRepository.findAll().stream()
                .filter(a -> a.getStatus() == AppointmentStatus.SCHEDULED)
                .filter(a -> a.getAppointmentTime() != null && a.getAppointmentTime().toLocalDate().equals(targetDate))
                .toList();

        for (Appointment appt : upcomingAppointments) {
            String dogCode = appt.getMedicalRecord().getDogCode();
            String timeStr = appt.getAppointmentTime().format(DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy"));
            String reason = appt.getReason() != null ? appt.getReason() : "Tái khám định kỳ";

            String message = String.format("Bé %s có lịch: %s vào lúc %s (3 ngày nữa)", dogCode, reason, timeStr);

            try {
                // Tái sử dụng chính cái Kafka Producer xịn sò của bạn
                notificationKafkaProducer.sendNotification(
                        "🔔 Nhắc nhở lịch hẹn",
                        message,
                        "APPOINTMENT_REMINDER"
                );
                log.info("🚀 Đã bắn thông báo nhắc nhở cho bé {}", dogCode);
            } catch (Exception e) {
                log.error("❌ Lỗi khi gửi nhắc nhở cho bé {}: {}", dogCode, e.getMessage());
            }
        }
        log.info("✅ [CRON JOB] Hoàn tất quét lịch hẹn.");
    }
}