package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MonHoc_Ky")
public class MonHoc_Ky {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_mon")
    private Integer idMon;

    @Column(name = "id_ki")
    private Integer idKi;

    @Column(name = "he_so")
    private Integer heSo;
}