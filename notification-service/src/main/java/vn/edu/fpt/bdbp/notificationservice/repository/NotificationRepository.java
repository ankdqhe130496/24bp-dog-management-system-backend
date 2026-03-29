package vn.edu.fpt.bdbp.notificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.notificationservice.entity.Notification;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    // Tự động sinh query sắp xếp theo thời gian giảm dần
    List<Notification> findAllByOrderByCreatedAtDesc();
}