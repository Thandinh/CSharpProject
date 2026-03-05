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
public class SuatChieuChiTiet {
    private int maSuatChieu;
    private Date ngayChieu;
    private Time gioBatDau;
    private String maPhim;
    private String tenPhim;
    private String daoDien;
    private int thoiLuong;
    private String moTa;
    private String maPhong;
    private String tenPhong;

    public SuatChieuChiTiet() {
    }

    public SuatChieuChiTiet(int maSuatChieu, Date ngayChieu, Time gioBatDau, String maPhim, String tenPhim, String daoDien, int thoiLuong, String moTa, String maPhong, String tenPhong) {
        this.maSuatChieu = maSuatChieu;
        this.ngayChieu = ngayChieu;
        this.gioBatDau = gioBatDau;
        this.maPhim = maPhim;
        this.tenPhim = tenPhim;
        this.daoDien = daoDien;
        this.thoiLuong = thoiLuong;
        this.moTa = moTa;
        this.maPhong = maPhong;
        this.tenPhong = tenPhong;
    }

    public int getMaSuatChieu() {
        return maSuatChieu;
    }

    public void setMaSuatChieu(int maSuatChieu) {
        this.maSuatChieu = maSuatChieu;
    }

    public Date getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(Date ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public Time getGioBatDau() {
        return gioBatDau;
    }

    public void setGioBatDau(Time gioBatDau) {
        this.gioBatDau = gioBatDau;
    }

    public String getMaPhim() {
        return maPhim;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public String getDaoDien() {
        return daoDien;
    }

    public void setDaoDien(String daoDien) {
        this.daoDien = daoDien;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    @Override
    public String toString() {
        return tenPhong;
    }
    
    
}
