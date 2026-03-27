package vn.edu.fpt.bdbp.vetservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "24bp_dms_prescription_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Builder
public class PrescriptionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    // --- CÁC TRƯỜNG BỔ SUNG TỪ TÀI LIỆU Y KHOA ---

    @Column(name = "dosage", length = 100)
    private String dosage; // Liều lượng (VD: 50mg/kg, 1 ống/con) [cite: 24, 37, 51]

    @Column(name = "usage_route", length = 100)
    private String usageRoute; // Đường dùng (VD: Uống, Tiêm bắp, Tiêm dưới da) [cite: 24, 34, 159]

    @Column(name = "frequency", length = 100)
    private String frequency; // Tần suất (VD: Chia 2 lần/ngày, Dùng liên tục 5 ngày) [cite: 51, 71, 110]

    // --- GIỮ NGUYÊN CÁC QUAN HỆ CŨ ---

    // Quan hệ N-1 với Visit
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id", nullable = false)
    @JsonIgnore
    private Visit visit;

    // Quan hệ N-1 với Drug thông qua cột 'code' của bảng Drug
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_code", referencedColumnName = "code", nullable = false)
    private Drug drug;

    // Bổ sung trường này để lấy drugCode nhanh khi cần mà không cần join toàn bộ Object Drug
    @Column(name = "drug_code", insertable = false, updatable = false)
    private String drugCode;
}