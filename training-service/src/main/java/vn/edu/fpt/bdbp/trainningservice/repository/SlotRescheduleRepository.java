package vn.edu.fpt.bdbp.trainningservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import vn.edu.fpt.bdbp.trainningservice.entity.Slot;
import vn.edu.fpt.bdbp.trainningservice.entity.SlotReschedule;

import java.util.List;
import java.util.Optional;

public interface SlotRescheduleRepository extends JpaRepository<SlotReschedule, Long> {
    @Modifying
    @Query("""
                UPDATE SlotReschedule r
                SET r.active = false
                WHERE r.slot.id = :slotId AND r.active = true
            """)
    void deactivateAllBySlotId(Long slotId);

    Optional<SlotReschedule> findBySlotIdAndActiveTrue(Long id);

}
