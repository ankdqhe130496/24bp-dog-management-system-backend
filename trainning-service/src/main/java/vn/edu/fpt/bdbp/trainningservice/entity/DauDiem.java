package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "DauDiem")
public class DauDiem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_bang_diem")
    private Integer idBangDiem;

    @Column(name = "id_loai_dau_diem")
    private Integer idLoaiDauDiem;

    @Column(name = "he_so")
    private Integer heSo;
}