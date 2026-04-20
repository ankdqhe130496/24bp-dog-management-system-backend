package vn.edu.fpt.bdbp.vetservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import vn.edu.fpt.bdbp.vetservice.dto.AppointmentRequest;
import vn.edu.fpt.bdbp.vetservice.entity.Appointment;
import vn.edu.fpt.bdbp.vetservice.entity.AppointmentStatus;
import vn.edu.fpt.bdbp.vetservice.service.AppointmentService;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AppointmentController.class)
@AutoConfigureMockMvc(addFilters = false)
class AppointmentControllerTest {

    private static final String BASE = "/api/v1/appointments";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AppointmentService appointmentService;

    @Test
    void getAll_returnsOk() throws Exception {
        when(appointmentService.getAllAppointments()).thenReturn(List.of());

        mockMvc.perform(get(BASE))
                .andExpect(status().isOk());
    }

    @Test
    void getById_returnsOk() throws Exception {
        Appointment a = Appointment.builder().id(1).build();
        when(appointmentService.getAppointmentById(1L)).thenReturn(a);

        mockMvc.perform(get(BASE + "/1"))
                .andExpect(status().isOk());
    }

    @Test
    void create_returnsOk() throws Exception {
        AppointmentRequest req = new AppointmentRequest();
        req.setDogCode("D1");
        req.setTime(LocalDateTime.of(2026, 6, 1, 10, 0));
        req.setReason("check");
        req.setDoctorName("Dr");
        when(appointmentService.createAppointment(any(AppointmentRequest.class))).thenReturn("ok");

        mockMvc.perform(post(BASE + "/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));
    }

    @Test
    void update_returnsOk() throws Exception {
        AppointmentRequest req = new AppointmentRequest();
        req.setStatus(AppointmentStatus.COMPLETED);
        Appointment out = Appointment.builder().id(1).build();
        when(appointmentService.update(eq(1L), any(AppointmentRequest.class))).thenReturn(out);

        mockMvc.perform(put(BASE + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        verify(appointmentService).update(eq(1L), any(AppointmentRequest.class));
    }

    @Test
    void delete_returnsOk() throws Exception {
        mockMvc.perform(delete(BASE + "/1"))
                .andExpect(status().isOk());

        verify(appointmentService).deleteAppointment(1L);
    }
}
