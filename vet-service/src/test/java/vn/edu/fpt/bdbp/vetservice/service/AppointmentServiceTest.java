package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.dto.AppointmentRequest;
import vn.edu.fpt.bdbp.vetservice.entity.Appointment;
import vn.edu.fpt.bdbp.vetservice.entity.AppointmentStatus;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.repository.AppointmentRepository;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private MedicalRecordRepository medicalRecordRepository;
    @Mock
    private NotificationKafkaProducer notificationKafkaProducer;

    @InjectMocks
    private AppointmentService appointmentService;

    @Test
    void getAllAppointments_delegates() {
        when(appointmentRepository.findAll()).thenReturn(List.of());
        assertTrue(appointmentService.getAllAppointments().isEmpty());
    }

    @Test
    void getAppointmentById_notFound_throws() {
        when(appointmentRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> appointmentService.getAppointmentById(1L));
    }

    @Test
    void getAppointmentById_found() {
        Appointment a = Appointment.builder().id(1).build();
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(a));
        assertSame(a, appointmentService.getAppointmentById(1L));
    }

    @Test
    void createAppointment_medicalRecordNotFound_throws() {
        AppointmentRequest req = new AppointmentRequest();
        req.setDogCode("X");
        when(medicalRecordRepository.findByDogCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> appointmentService.createAppointment(req));
    }

    @Test
    void createAppointment_success_sendsKafka() {
        MedicalRecord mr = new MedicalRecord();
        mr.setDogCode("D1");
        when(medicalRecordRepository.findByDogCode("D1")).thenReturn(Optional.of(mr));
        AppointmentRequest req = new AppointmentRequest();
        req.setDogCode("D1");
        req.setTime(LocalDateTime.of(2026, 6, 1, 10, 30));
        req.setReason("check");
        req.setDoctorName("Dr");
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(inv -> inv.getArgument(0));

        String msg = appointmentService.createAppointment(req);

        assertTrue(msg.contains("D1"));
        verify(notificationKafkaProducer).sendNotification(anyString(), anyString(), eq("APPOINTMENT_CREATE"));
    }

    @Test
    void createAppointment_kafkaFailure_stillReturnsSuccess() {
        MedicalRecord mr = new MedicalRecord();
        mr.setDogCode("D1");
        when(medicalRecordRepository.findByDogCode("D1")).thenReturn(Optional.of(mr));
        doThrow(new RuntimeException("kafka down")).when(notificationKafkaProducer)
                .sendNotification(anyString(), anyString(), anyString());
        AppointmentRequest req = new AppointmentRequest();
        req.setDogCode("D1");
        req.setTime(LocalDateTime.now());
        when(appointmentRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        assertDoesNotThrow(() -> appointmentService.createAppointment(req));
    }

    @Test
    void update_statusChange_sendsUpdateKafka() {
        MedicalRecord mr = new MedicalRecord();
        mr.setDogCode("D1");
        Appointment existing = Appointment.builder()
                .id(1)
                .medicalRecord(mr)
                .status(AppointmentStatus.SCHEDULED)
                .appointmentTime(LocalDateTime.of(2026, 1, 1, 9, 0))
                .build();
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(appointmentRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        AppointmentRequest req = new AppointmentRequest();
        req.setStatus(AppointmentStatus.COMPLETED);

        appointmentService.update(1L, req);

        verify(notificationKafkaProducer).sendNotification(anyString(), anyString(), eq("APPOINTMENT_UPDATE"));
    }

    @Test
    void update_noChange_skipsKafka() {
        MedicalRecord mr = new MedicalRecord();
        mr.setDogCode("D1");
        LocalDateTime t = LocalDateTime.of(2026, 1, 1, 9, 0);
        Appointment existing = Appointment.builder()
                .id(1)
                .medicalRecord(mr)
                .status(AppointmentStatus.SCHEDULED)
                .appointmentTime(t)
                .build();
        when(appointmentRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(appointmentRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        AppointmentRequest req = new AppointmentRequest();
        req.setStatus(AppointmentStatus.SCHEDULED);
        req.setTime(t);

        appointmentService.update(1L, req);

        verify(notificationKafkaProducer, never()).sendNotification(anyString(), anyString(), eq("APPOINTMENT_UPDATE"));
    }

    @Test
    void deleteAppointment_sendsDeleteKafka() {
        MedicalRecord mr = new MedicalRecord();
        mr.setDogCode("D1");
        Appointment a = Appointment.builder().id(3).medicalRecord(mr).build();
        when(appointmentRepository.findById(3L)).thenReturn(Optional.of(a));

        appointmentService.deleteAppointment(3L);

        verify(appointmentRepository).delete(a);
        verify(notificationKafkaProducer).sendNotification(anyString(), contains("D1"), eq("APPOINTMENT_DELETE"));
    }
}
