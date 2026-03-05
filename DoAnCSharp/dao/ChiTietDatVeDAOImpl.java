/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ChiTietDatVe;

/**
 *
 * @author Asus
 */
public class ChiTietDatVeDAOImpl implements ChiTietDatVeDAO {

    @Override
    public List<ChiTietDatVe> getListByMaDatVe(int maDatVe) {
        String sql = "SELECT * FROM `chitietdatve` WHERE ma_dat_ve = ?";
        List<ChiTietDatVe> list = new ArrayList<>();

        try (Connection con = DBConnect.getConnection(); PreparedStatement p = con.prepareStatement(sql)) {

            p.setInt(1, maDatVe);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    ChiTietDatVe ctdv = new ChiTietDatVe();
                    ctdv.setId(r.getInt("id"));
                    ctdv.setMaDatVe(r.getInt("ma_dat_ve"));
                    ctdv.setMaGhe(r.getString("ma_ghe") != null ? r.getString("ma_ghe") : "");
                    ctdv.setMaPhong(r.getString("ma_phong") != null ? r.getString("ma_phong") : "");
                    ctdv.setGiaVe(r.getDouble("gia_ve"));
                    list.add(ctdv);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi truy vấn getListByMaDatVe: " + e.getMessage());
        }

        return list;
    }

    @Override
    public boolean insert(ChiTietDatVe chiTietDatVe) {
        String sql = "INSERT INTO ChiTietDatVe (ma_dat_ve, ma_ghe, ma_phong, gia_ve) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnect.getConnection(); PreparedStatement p = con.prepareStatement(sql)) {
            p.setInt(1, chiTietDatVe.getMaDatVe());
            p.setString(2, chiTietDatVe.getMaGhe());
            p.setString(3, chiTietDatVe.getMaPhong());
            p.setDouble(4, chiTietDatVe.getGiaVe());

            int rowsAffected = p.executeUpdate();
            return rowsAffected > 0;  
        } catch (Exception e) {
            e.printStackTrace();
            return false; 
        }
    }

}
