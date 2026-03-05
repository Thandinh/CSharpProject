/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.SuatChieu;
import model.SuatChieuChiTiet;

/**
 *
 * @author Asus
 */
public class SuatChieuDAOImpl implements SuatChieuDAO {

    @Override
    public List<SuatChieuChiTiet> getList() {
        String sql = "SELECT "
                + "sc.ma_suat_chieu, "
                + "sc.ngay, "
                + "sc.gio_bat_dau, "
                + "p.ma_phim, "
                + "p.ten_phim, "
                + "p.dao_dien, "
                + "p.thoi_luong, "
                + "p.mo_ta, "
                + "pc.ma_phong, "
                + "pc.ten_phong "
                + "FROM "
                + "suatchieu sc "
                + "JOIN "
                + "phim p ON sc.ma_phim = p.ma_phim "
                + "JOIN "
                + "phongchieu pc ON sc.ma_phong = pc.ma_phong "
                + "ORDER BY "
                + "sc.ngay ASC, "
                + "sc.gio_bat_dau ASC;";
        List<SuatChieuChiTiet> list = new ArrayList<>();
        try (
                Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                SuatChieuChiTiet sc = new SuatChieuChiTiet();

                sc.setMaSuatChieu(rs.getInt("ma_suat_chieu"));
                sc.setNgayChieu(rs.getDate("ngay"));
                sc.setGioBatDau(rs.getTime("gio_bat_dau"));
                sc.setMaPhim(rs.getString("ma_phim"));
                sc.setTenPhim(rs.getString("ten_phim"));
                sc.setDaoDien(rs.getString("dao_dien"));
                sc.setThoiLuong(rs.getInt("thoi_luong"));
                sc.setMoTa(rs.getString("mo_ta"));
                sc.setMaPhong(rs.getString("ma_phong"));
                sc.setTenPhong(rs.getString("ten_phong"));
                list.add(sc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean insert(SuatChieu sc) {
        String sql = "INSERT INTO suatchieu(ngay, gio_bat_dau, ma_phong, ma_phim) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, new Date(sc.getNgayChieu().getTime()));
            ps.setTime(2, sc.getGioBatDau());
            ps.setString(3, sc.getMaPhong());
            ps.setString(4, sc.getMaPhim());
            int rowInserted = ps.executeUpdate();
            return rowInserted > 0;
        } catch (Exception e) {
            System.err.println("Lỗi khi chèn dữ liệu vào suat_chieu: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String maSuatChieu) {
        String sql = "DELETE FROM suatchieu WHERE ma_suat_chieu = ?";
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maSuatChieu);

            int rowsDeleted = ps.executeUpdate();

            return rowsDeleted > 0;
        } catch (Exception e) {
            System.err.println("Lỗi khi xóa dữ liệu từ suat_chieu: " + e.getMessage());
            return false;
        }
    }

    @Override
    public int countSuatChieu() {
        String sql = "SELECT COUNT(*) FROM suatchieu";
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

}
