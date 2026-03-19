package vn.edu.fpt.bdbp.notificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.notificationservice.entity.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {
}