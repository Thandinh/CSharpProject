/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Time;
import java.util.Date;

/**
 *
 * @author Asus
 */
public class DatVe {
    private int maDatVe;
    private String maNhanVien;
    private String maKhachHang;
    private int maSuatChieu;
    private Date ngayDat;
    private Time gioDat;
    private double tongTien;

    public DatVe() {
    }

    public DatVe(int maDatVe, String maNhanVien, String maKhachHang, int maSuatChieu, Date ngayDat, Time gioDat, double tongTien) {
        this.maDatVe = maDatVe;
        this.maNhanVien = maNhanVien;
        this.maKhachHang = maKhachHang;
        this.maSuatChieu = maSuatChieu;
        this.ngayDat = ngayDat;
        this.gioDat = gioDat;
        this.tongTien = tongTien;
    }

    public int getMaDatVe() {
        return maDatVe;
    }

    public void setMaDatVe(int maDatVe) {
        this.maDatVe = maDatVe;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public void setMaKhachHang(String maKhachHang) {
        this.maKhachHang = maKhachHang;
    }

    public int getMaSuatChieu() {
        return maSuatChieu;
    }

    public void setMaSuatChieu(int maSuatChieu) {
        this.maSuatChieu = maSuatChieu;
    }

    public Date getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(Date ngayDat) {
        this.ngayDat = ngayDat;
    }

    public Time getGioDat() {
        return gioDat;
    }

    public void setGioDat(Time gioDat) {
        this.gioDat = gioDat;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }
    
    
}
