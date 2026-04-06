package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Bảng tra cứu trạng thái chó (24dp_dms_dog_status): FK dog_status_id từ Dog / DogHistory.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_dog_status")
public class DogStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "status_name", nullable = false)
    private String statusName;
}
