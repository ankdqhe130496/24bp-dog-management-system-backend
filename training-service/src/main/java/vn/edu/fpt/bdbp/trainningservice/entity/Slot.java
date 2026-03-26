package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.trainningservice.util.SlotStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "24bp_dms_slot")
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private int slotOrder;

    // lưu int trong DB
    @Column(nullable = false)
    private int status;

    @ManyToOne
    @JoinColumn(name = "week_id", nullable = false)
    private SyllabusWeek week;

    // ===== Helper dùng enum cho đỡ lú =====

    public SlotStatus getStatusEnum() {
        return SlotStatus.fromValue(this.status);
    }

    public void setStatusEnum(SlotStatus status) {
        this.status = status.getValue();
    }
}