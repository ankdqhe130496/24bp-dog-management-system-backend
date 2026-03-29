package vn.edu.fpt.bdbp.vetservice.entity;

public enum AppointmentStatus {
    SCHEDULED,  // Đã lên lịch, chờ đến ngày khám
    COMPLETED,  // Đã khám xong (lúc này bác sĩ sẽ tạo Visit)
    CANCELLED   // Đã hủy lịch
}