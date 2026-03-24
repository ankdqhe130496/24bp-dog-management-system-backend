package vn.edu.fpt.bdbp.vetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.vetservice.entity.Appointment;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Lấy tất cả và sắp xếp theo thời gian mới nhất
    @Query("SELECT a FROM Appointment a JOIN FETCH a.medicalRecord ORDER BY a.appointmentTime DESC")
    List<Appointment> findAllOrderByTime();
}