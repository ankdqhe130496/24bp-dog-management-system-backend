package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "24bp_dms_disease_dictionary")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Builder
public class DiseaseDictionary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "disease_code", unique = true, nullable = false, length = 50)
    private String diseaseCode;

    @Column(length = 100)
    private String category; // Tiêu hoá, Hô hấp, Truyền nhiễm...

    @Column(name = "disease_name", nullable = false, length = 255)
    private String diseaseName;

    @Column(columnDefinition = "TEXT")
    private String causes; // Nguyên nhân [cite: 1, 26, 38]

    @Column(columnDefinition = "TEXT")
    private String symptoms; // Triệu chứng lâm sàng [cite: 5, 28, 39]

    @Column(columnDefinition = "TEXT")
    private String prevention; // Cách phòng bệnh [cite: 13, 29, 46]

    @Column(name = "treatment_protocol", columnDefinition = "TEXT")
    private String treatmentProtocol; // Phác đồ điều trị chuẩn [cite: 24, 37, 54]

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}