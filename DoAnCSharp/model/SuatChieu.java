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
public class SuatChieu {

    private int maSuatChieu;
    private Date ngayChieu;
    private Time gioBatDau;
    private String maPhong;
    private String maPhim;

    public SuatChieu() {
    }

    public SuatChieu(int maSuatChieu, Date ngayChieu, Time gioBatDau, String maPhong, String maPhim) {
        this.maSuatChieu = maSuatChieu;
        this.ngayChieu = ngayChieu;
        this.gioBatDau = gioBatDau;
        this.maPhong = maPhong;
        this.maPhim = maPhim;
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

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public String getMaPhim() {
        return maPhim;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }
    
    
}
