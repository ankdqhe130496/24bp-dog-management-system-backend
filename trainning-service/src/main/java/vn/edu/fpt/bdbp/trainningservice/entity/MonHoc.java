package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MonHoc")
public class MonHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_mon", unique = true)
    private String maMon;

    @Column(name = "ten_mon")
    private String tenMon;

    @Column(name = "loai_mon")
    private Boolean loaiMon;

    @Column(name = "mo_ta", columnDefinition = "TEXT")
    private String moTa;

    @Column(name = "hoat_dong")
    private Boolean hoatDong;

    @Column(name = "ma_chuyen_nganh")
    private String maChuyenNganh;

    @Column(name = "ten_chuyen_nganh")
    private String tenChuyenNganh;
}