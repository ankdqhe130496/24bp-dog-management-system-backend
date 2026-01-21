package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "BangDiem")
public class BangDiem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "so_hieu")
    private String soHieu;

    @Column(name = "id_monhoc_ky")
    private Integer idMonHocKy;

    @Column(name = "diem")
    private Float diem;
}