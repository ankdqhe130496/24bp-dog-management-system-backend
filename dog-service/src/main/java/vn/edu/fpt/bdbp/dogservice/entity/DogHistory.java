package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.DogStatus;
import vn.edu.fpt.bdbp.dogservice.util.DogStatusDbConverter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_dog_history")
public class DogHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "dog_code", referencedColumnName = "dog_code")
    private Dog dog;

    @Column(name = "dog_status")
    @Convert(converter = DogStatusDbConverter.class)
    private DogStatus dogStatus;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "approve_by")
    private String approveBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "approve_date")
    private LocalDateTime approveDate;
}
