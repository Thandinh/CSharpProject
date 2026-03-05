/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Asus
 */
public class ChiTietDatVe {
    private int id;
    private int maDatVe;
    private String maGhe;
    private String maPhong;
    private double giaVe;

    public ChiTietDatVe() {
    }

    public ChiTietDatVe(int id, int maDatVe, String maGhe, String maPhong, double giaVe) {
        this.id = id;
        this.maDatVe = maDatVe;
        this.maGhe = maGhe;
        this.maPhong = maPhong;
        this.giaVe = giaVe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMaDatVe() {
        return maDatVe;
    }

    public void setMaDatVe(int maDatVe) {
        this.maDatVe = maDatVe;
    }

    public String getMaGhe() {
        return maGhe;
    }

    public void setMaGhe(String maGhe) {
        this.maGhe = maGhe;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public double getGiaVe() {
        return giaVe;
    }

    public void setGiaVe(double giaVe) {
        this.giaVe = giaVe;
    }
    
    
}
