package vn.edu.fpt.bdbp.dogservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "24dp_dms_dog")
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

    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

    @ManyToOne
    @JoinColumn(name = "dog_status_id", nullable = false)
    private DogStatus dogStatus;

    @ManyToOne
    @JoinColumn(
            name = "breeding_status_id",
            referencedColumnName = "breeding_status_id"
    )
    private BreedingStatus breedingStatus;

    @Column(name = "is_death")
    private boolean isDeath;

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

    @ManyToOne
    @JoinColumn(name = "couple_id")
    private Couple couple;

    @ManyToOne
    @JoinColumn(name = "feeding_level_id")
    private FeedingLevel feedingLevel;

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
