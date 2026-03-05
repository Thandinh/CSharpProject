/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.KhachHang;

/**
 *
 * @author Asus
 */
public class KhachHangDAOImpl implements KhachHangDAO {

    @Override
    public List<KhachHang> getList() {
        Connection con = DBConnect.getConnection();
        String sql = "SELECT * FROM khachhang";
        List<KhachHang> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                KhachHang kh = new KhachHang();
                kh.setSdt(rs.getString("sdt"));
                kh.setHoTen(rs.getString("ho_ten"));
                kh.setGioiTinh(rs.getBoolean("gioi_tinh"));
                kh.setDiaChi(rs.getString("dia_chi"));
                kh.setNgaySinh(rs.getDate("ngay_sinh"));
                list.add(kh);
            }
            rs.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean insertOrUpdate(KhachHang kh) {
        String sql = "INSERT INTO khachhang (sdt, ho_ten, gioi_tinh, dia_chi, ngay_sinh) "
                + "VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE ho_ten = VALUES(ho_ten), gioi_tinh = VALUES(gioi_tinh), dia_chi = VALUES(dia_chi), ngay_sinh = VALUES(ngay_sinh);";

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kh.getSdt());
            ps.setString(2, kh.getHoTen());
            ps.setBoolean(3, kh.isGioiTinh());
            ps.setString(4, kh.getDiaChi());
            ps.setDate(5, new Date(kh.getNgaySinh().getTime()));
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String maKH) {
        String sql = "DELETE FROM khachhang WHERE sdt = ?";
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maKH);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public KhachHang findById(String maKh) {
        Connection con = DBConnect.getConnection();
        String sql = "SELECT * FROM khachhang WHERE sdt = ?";
        KhachHang kh = null;
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maKh);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                kh = new KhachHang();
                kh.setSdt(rs.getString("sdt"));
                kh.setHoTen(rs.getString("ho_ten"));
                kh.setGioiTinh(rs.getBoolean("gioi_tinh"));
                kh.setDiaChi(rs.getString("dia_chi"));
                kh.setNgaySinh(rs.getDate("ngay_sinh"));

            }
            rs.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return kh;
    }

    @Override
    public int countCustomers() {
        String sql = "SELECT COUNT(*) FROM khachhang";
        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
