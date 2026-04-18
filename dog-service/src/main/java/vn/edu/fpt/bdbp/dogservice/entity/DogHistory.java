package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogHistoryType;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_dog_history", indexes = {
        @Index(name = "idx_dog_history_dog_event", columnList = "dog_code,event_time"),
        @Index(name = "idx_dog_history_type_event", columnList = "history_type,event_time")
})
public class DogHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "dog_code", referencedColumnName = "dog_code")
    private Dog dog;

    @ManyToOne
    @JoinColumn(name = "dog_status_id")
    private DogStatus dogStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "history_type", nullable = false, length = 50)
    private DogHistoryType historyType;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "change_summary", columnDefinition = "TEXT")
    private String changeSummary;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "birthdate")
    private java.time.LocalDate birthDate;

    @Column(name = "gender", length = 50)
    private String gender;

    @Column(name = "breed_id")
    private Long breedId;

    @Column(name = "breed_name", length = 100)
    private String breedName;

    @Column(name = "couple_id")
    private Long coupleId;

    @Column(name = "couple_dad_dog_code", length = 100)
    private String coupleDadDogCode;

    @Column(name = "couple_mom_dog_code", length = 100)
    private String coupleMomDogCode;

    @Column(name = "color", length = 50)
    private String color;

    @Column(name = "unit_code", length = 100)
    private String unitCode;

    @Column(name = "unit_name", length = 255)
    private String unitName;

    @Column(name = "birth_place", length = 255)
    private String birthPlace;

    @Column(name = "major_code", length = 100)
    private String majorCode;

    @Column(name = "major_name", length = 255)
    private String majorName;

    @Column(name = "caretaker", length = 255)
    private String caretaker;

    @Column(name = "breeding_readiness", length = 50)
    private String breedingReadiness;

    @Column(name = "is_death")
    private Boolean death;

    @Column(name = "criteria_snapshot", columnDefinition = "TEXT")
    private String criteriaSnapshot;

    @Column(name = "event_time", nullable = false)
    private LocalDateTime eventTime;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "approve_by")
    private String approveBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "approve_date")
    private LocalDateTime approveDate;
}
