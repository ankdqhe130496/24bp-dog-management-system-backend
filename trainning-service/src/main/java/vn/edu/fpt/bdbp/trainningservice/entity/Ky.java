package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Ky")
public class Ky {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_ky")
    private String maKy;

    @Column(name = "ngay_bat_dau")
    @Temporal(TemporalType.DATE)
    private Date ngayBatDau;

    @Column(name = "ngay_ket_thuc")
    @Temporal(TemporalType.DATE)
    private Date ngayKetThuc;

    @Column(name = "trang_thai")
    private Boolean trangThai;
}