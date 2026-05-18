package com.re.bai4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SinhVien {
    private String maSV;
    private String hoTen;
    private double diemTB;
}