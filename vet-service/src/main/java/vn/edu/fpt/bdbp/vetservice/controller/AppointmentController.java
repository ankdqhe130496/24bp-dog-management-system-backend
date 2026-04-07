package vn.edu.fpt.bdbp.vetservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.vetservice.dto.AppointmentRequest;
import vn.edu.fpt.bdbp.vetservice.entity.Appointment;
import vn.edu.fpt.bdbp.vetservice.entity.AppointmentStatus;
import vn.edu.fpt.bdbp.vetservice.service.AppointmentService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    // --- 1. LẤY TOÀN BỘ DANH SÁCH ---
    @GetMapping
    public ResponseEntity<List<Appointment>> getAll() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    // --- 2. LẤY CHI TIẾT THEO ID ---
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    // --- 3. TẠO MỚI LỊCH KHÁM ---
    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody AppointmentRequest request) {
        String result = appointmentService.createAppointment(request);
        return ResponseEntity.ok(result);
    }

    // --- 4. CẬP NHẬT TRẠNG THÁI (Đã hẹn -> Hoàn thành/Hủy) ---
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> update(
            @PathVariable Long id,
            @RequestBody AppointmentRequest request) {
        return ResponseEntity.ok(appointmentService.update(id, request));
    }

    // --- 5. XÓA LỊCH KHÁM ---
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.ok("Đã xóa lịch hẹn thành công!");
    }
    // --- 6. TẠO LỊCH KHÁM HÀNG LOẠT (CHIẾN DỊCH Y TẾ) ---
    @PostMapping("/bulk-create")
    public ResponseEntity<String> createBulk(
            @RequestBody vn.edu.fpt.bdbp.vetservice.dto.BulkAppointmentRequest request) {
        String result = appointmentService.createBulkAppointments(request);
        return ResponseEntity.ok(result);
    }
}