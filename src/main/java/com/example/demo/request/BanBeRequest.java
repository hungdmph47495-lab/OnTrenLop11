package com.example.demo.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BanBeRequest {
    private Long id;

    private String maBB;

    private String tenBB;

    private Boolean diaChi;

    private Date ngaySinh;

    private Long idMoiQuanHe;
}
