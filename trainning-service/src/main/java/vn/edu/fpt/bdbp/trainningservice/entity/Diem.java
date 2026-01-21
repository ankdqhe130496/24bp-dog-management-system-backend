package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Diem")
public class Diem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_dau_diem")
    private Integer idDauDiem;

    @Column(name = "diem_so")
    private Double diemSo;

    @Column(name = "ghi_chu", columnDefinition = "TEXT")
    private String ghiChu;
}