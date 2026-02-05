package com.example.quanlydiemsv.Model;

import java.io.Serializable;

public class SinhVien implements Serializable {
    private int id;
    private String tenSV;

    private String tenMonHoc;

    private float diemChuyenCan;

    private float diemKT;

    private float diemThi;
    private String avatar;

    public SinhVien(String tenSV, String tenMonHoc, float diemChuyenCan, float diemKT, float diemThi, String avatar) {
        this.tenSV = tenSV;
        this.tenMonHoc = tenMonHoc;
        this.diemChuyenCan = diemChuyenCan;
        this.diemKT = diemKT;
        this.diemThi = diemThi;
        this.avatar = avatar;
    }

    public SinhVien(int id, String tenSV, String tenMonHoc, float diemChuyenCan, float diemKT, float diemThi, String avatar) {
        this.id = id;
        this.tenSV = tenSV;
        this.tenMonHoc = tenMonHoc;
        this.diemChuyenCan = diemChuyenCan;
        this.diemKT = diemKT;
        this.diemThi = diemThi;
        this.avatar = avatar;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenSV() {
        return tenSV;
    }

    public void setTenSV(String tenSV) {
        this.tenSV = tenSV;
    }

    public String getTenMonHoc() {
        return tenMonHoc;
    }

    public void setTenMonHoc(String tenMonHoc) {
        this.tenMonHoc = tenMonHoc;
    }

    public float getDiemChuyenCan() {
        return diemChuyenCan;
    }

    public void setDiemChuyenCan(float diemChuyenCan) {
        this.diemChuyenCan = diemChuyenCan;
    }

    public float getDiemKT() {
        return diemKT;
    }

    public void setDiemKT(float diemKT) {
        this.diemKT = diemKT;
    }

    public float getDiemThi() {
        return diemThi;
    }

    public void setDiemThi(float diemThi) {
        this.diemThi = diemThi;
    }
}
