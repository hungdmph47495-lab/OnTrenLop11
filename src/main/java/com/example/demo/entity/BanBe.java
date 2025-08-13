package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ban")
public class BanBe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma")
    private String maBB;

    @Column(name = "ho_ten")
    private String tenBB;

    @Column(name = "dia_chi")
    private Boolean diaChi;

    @Column(name = "ngay_sinh")
    private Date ngaySinh;

    @ManyToOne
    @JoinColumn(name = "moi_quan_he_id", referencedColumnName = "id")
    private MoiQuanHe mqh;

}
