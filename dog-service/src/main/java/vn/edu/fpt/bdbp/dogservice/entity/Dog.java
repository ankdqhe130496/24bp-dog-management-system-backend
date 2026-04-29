package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vn.edu.fpt.bdbp.dogservice.util.converter.BreedingReadinessDbConverter;
import vn.edu.fpt.bdbp.dogservice.util.converter.GenderDbConverter;
import vn.edu.fpt.bdbp.dogservice.util.converter.ParentSourceDbConverter;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "24dp_dms_dog",
        indexes = {
                @Index(name = "idx_dog_dog_code", columnList = "dog_code"),
                @Index(name = "idx_dog_dad_dog_code", columnList = "dad_dog_code"),
                @Index(name = "idx_dog_mom_dog_code", columnList = "mom_dog_code"),
                @Index(name = "idx_dog_parent_codes", columnList = "dad_dog_code, mom_dog_code")
        }
)
public class Dog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "birthdate")
    private LocalDate birthDate;

    @Column(name = "dog_code", unique = true)
    private String dogCode;

    @Column(name = "gender")
    @Convert(converter = GenderDbConverter.class)
    private Gender gender;

    @ManyToOne
    @JoinColumn(name = "dog_status_id", nullable = false)
    private DogStatus dogStatus;

    @Column(name = "is_death")
    private boolean isDeath;

    /** Sẵn sàng phối (chó cái + chó giống); lưu theo label tiếng Việt. Cột DB: thêm thủ công nếu chưa có. */
    @Column(name = "breeding_readiness", length = 50)
    @Convert(converter = BreedingReadinessDbConverter.class)
    private BreedingReadinessStatus breedingReadiness;

    @Column(name = "dad_dog_name")
    private String dadDogName;

    @Column(name = "dad_dog_code")
    private String dadDogCode;

    @Column(name = "dad_dog_birthyear")
    private Integer dadDogBirthyear;

    @Column(name = "dad_dog_address")
    private String dadDogAddress;

    @Column(name = "mom_dog_name")
    private String momDogName;

    @Column(name = "mom_dog_code")
    private String momDogCode;

    @Column(name = "mom_dog_birthyear")
    private Integer momDogBirthyear;

    @Column(name = "mom_dog_address")
    private String momDogAddress;

    /** Nguồn thông tin bố/mẹ: từ cặp phối giống nội bộ hoặc nhập tay. */
    @Column(name = "parent_source", length = 50)
    @Convert(converter = ParentSourceDbConverter.class)
    private ParentSource parentSource;

    @ManyToOne
    @JoinColumn(name = "couple_id")
    private Couple couple;

    @ManyToOne
    @JoinColumn(name = "breed_id")
    private Breed breed;

    @Column(name = "color", length = 50)
    private String color;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "created_by", length = 50)
    private String createdBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    /** FK logic tới đơn vị (unit-service / 24bp_dms_unit.id); có thể null với dữ liệu cũ. */
    @Column(name = "unit_id")
    private Integer unitId;

    @Column(name = "unit_code")
    private String unitCode;

    @Column(name = "unit_name")
    private String unitName;

    @Column(name = "birth_place")
    private String birthPlace;

    @Column(name = "major_code")
    private String majorCode;

    @Column(name = "major_name")
    private String majorName;

    @Column(name = "caretaker")
    private String caretaker;

    @OneToMany
    @JoinColumn(name = "dog_code", referencedColumnName = "dog_code")
    private List<Photo> photos;
}
