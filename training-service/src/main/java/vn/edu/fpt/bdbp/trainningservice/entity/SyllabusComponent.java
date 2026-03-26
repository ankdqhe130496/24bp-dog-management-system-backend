package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "24bp_dms_syllabus_component")
public class SyllabusComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // TEST, FINAL, KTTX, KTĐK...
    private Double weight;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private SyllabusComponent parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<SyllabusComponent> children = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "syllabus_id")
    private Syllabus syllabus;
}