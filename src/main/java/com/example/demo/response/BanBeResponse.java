package com.example.demo.response;

import com.example.demo.entity.BanBe;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BanBeResponse {
    private Long id;

    private String maBB;

    private String tenBB;

    private Boolean diaChi;

    private Date ngaySinh;

    private String maMQH;

    private String loaiMQH;

    public BanBeResponse(BanBe banBe) {
        this.id = banBe.getId();
        this.maBB = banBe.getMaBB();
        this.tenBB = banBe.getTenBB();
        this.diaChi = banBe.getDiaChi();
        this.ngaySinh = banBe.getNgaySinh();
        this.maMQH = banBe.getMqh().getMaMQH();
        this.loaiMQH = banBe.getMqh().getLoaiMQH();
    }
}
