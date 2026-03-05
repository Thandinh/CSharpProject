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
import model.NhanVien;

/**
 *
 * @author Asus
 */
public class NhanVienDAOImpl implements NhanVienDAO {

    @Override
    public List<NhanVien> getList() {
        Connection con = DBConnect.getConnection();
        String sql = "SELECT * FROM nhanvien";
        List<NhanVien> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setMaNhanVien(rs.getString("ma_nhan_vien"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setSdt(rs.getString("sdt"));
                nv.setGioiTinh(rs.getBoolean("gioi_tinh"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setChucVu(rs.getString("chuc_vu"));
                nv.setTenTaiKhoan(rs.getString("ten_tai_khoan"));
                nv.setMatKhau(rs.getString("mat_khau"));
                nv.setTinhTrang(rs.getBoolean("tinh_trang"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
                list.add(nv);
            }
            rs.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean insertOrUpdate(NhanVien nhanVien) {
        String sql = "INSERT INTO nhanvien(ma_nhan_vien, ho_ten, sdt, gioi_tinh, dia_chi, chuc_vu, ten_tai_khoan, mat_khau, tinh_trang, ngay_sinh) "
                + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE ho_ten = VALUES(ho_ten), sdt = VALUES(sdt), gioi_tinh = VALUES(gioi_tinh), "
                + "dia_chi = VALUES(dia_chi), chuc_vu = VALUES(chuc_vu), ten_tai_khoan = VALUES(ten_tai_khoan), "
                + "mat_khau = VALUES(mat_khau), tinh_trang = VALUES(tinh_trang), ngay_sinh = VALUES(ngay_sinh);";

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nhanVien.getMaNhanVien());
            ps.setString(2, nhanVien.getHoTen());
            ps.setString(3, nhanVien.getSdt());
            ps.setBoolean(4, nhanVien.isGioiTinh());
            ps.setString(5, nhanVien.getDiaChi());
            ps.setString(6, nhanVien.getChucVu());
            ps.setString(7, nhanVien.getTenTaiKhoan());
            ps.setString(8, nhanVien.getMatKhau());
            ps.setBoolean(9, nhanVien.isTinhTrang());
            ps.setDate(10, new Date(nhanVien.getNgaySinh().getTime()));

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String maNhanVien) {
        String sql = "DELETE FROM nhanvien WHERE ma_nhan_vien = ?";

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maNhanVien);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public NhanVien findById(String maNv) {
        Connection con = DBConnect.getConnection();
        String sql = "SELECT * FROM nhanvien WHERE ma_nhan_vien = ?";
        NhanVien nv = null;
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maNv);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                nv = new NhanVien();
                nv.setMaNhanVien(rs.getString("ma_nhan_vien"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setSdt(rs.getString("sdt"));
                nv.setGioiTinh(rs.getBoolean("gioi_tinh"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setChucVu(rs.getString("chuc_vu"));
                nv.setTenTaiKhoan(rs.getString("ten_tai_khoan"));
                nv.setMatKhau(rs.getString("mat_khau"));
                nv.setTinhTrang(rs.getBoolean("tinh_trang"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
            }
            rs.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nv;
    }

    @Override
    public NhanVien findByUsernameAndPassword(String tenTaiKhoan, String matKhau) {
        Connection con = DBConnect.getConnection();
        String sql = "SELECT * FROM nhanvien WHERE ten_tai_khoan = ? AND mat_khau = ?";
        
        NhanVien nv = null;
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenTaiKhoan);
            ps.setString(2, matKhau);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                nv = new NhanVien();
                nv.setMaNhanVien(rs.getString("ma_nhan_vien"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setSdt(rs.getString("sdt"));
                nv.setGioiTinh(rs.getBoolean("gioi_tinh"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setChucVu(rs.getString("chuc_vu"));
                nv.setTenTaiKhoan(rs.getString("ten_tai_khoan"));
                nv.setMatKhau(rs.getString("mat_khau"));
                nv.setTinhTrang(rs.getBoolean("tinh_trang"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
            }
            rs.close();
            ps.close();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nv;
    }

}
