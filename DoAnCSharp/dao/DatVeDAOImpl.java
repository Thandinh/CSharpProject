/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.DatVe;

/**
 *
 * @author Asus
 */
public class DatVeDAOImpl implements DatVeDAO {

    @Override
    public List<DatVe> getList() {
        String sql = "SELECT * FROM `datve` WHERE 1";
        List<DatVe> list = new ArrayList<>();
        try (Connection con = DBConnect.getConnection(); PreparedStatement p = con.prepareStatement(sql)) {
            ResultSet r = p.executeQuery();
            while (r.next()) {
                DatVe dv = new DatVe();
                dv.setMaDatVe(r.getInt("ma_dat_ve"));
                dv.setMaNhanVien(r.getString("ma_nhan_vien"));
                dv.setMaKhachHang(r.getString("ma_khach_hang"));
                dv.setMaSuatChieu(r.getInt("ma_suat_chieu"));
                dv.setNgayDat(r.getDate("ngay_dat"));
                dv.setGioDat(r.getTime("gio_dat"));
                dv.setTongTien(r.getDouble("tong_tien"));
                list.add(dv);
            }
            con.close();
            r.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean delete(int maDatVe) {
        String sql = "DELETE FROM `datve` WHERE ma_dat_ve = ?";
        try (Connection con = DBConnect.getConnection(); PreparedStatement p = con.prepareStatement(sql)) {
            p.setInt(1, maDatVe);
            int rowsAffected = p.executeUpdate();
            con.close();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

//    @Override
//    public boolean insert(DatVe dv) {
//        String sql = "INSERT INTO datve (ma_nhan_vien, ma_khach_hang, ma_suat_chieu, tong_tien) "
//                + "VALUES (?, ?, ?, ?)";
//        try (Connection con = DBConnect.getConnection(); PreparedStatement p = con.prepareStatement(sql)) {
//            p.setString(1, dv.getMaNhanVien());
//            p.setString(2, dv.getMaKhachHang());
//            p.setInt(3, dv.getMaSuatChieu());
//            p.setDouble(4, 0);
//
//            int rowsAffected = p.executeUpdate();
//            return rowsAffected > 0;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
    @Override
    public int insert(DatVe dv) {
        String sql = "INSERT INTO datve (ma_nhan_vien, ma_khach_hang, ma_suat_chieu, tong_tien) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnect.getConnection(); PreparedStatement p = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            p.setString(1, dv.getMaNhanVien());
            p.setString(2, dv.getMaKhachHang());
            p.setInt(3, dv.getMaSuatChieu());
            p.setDouble(4, 0); 

            int rowsAffected = p.executeUpdate();

            if (rowsAffected > 0) {
                ResultSet rs = p.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1); // Trả về mã đặt vé vừa tạo
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0; // Trả về null nếu có lỗi
    }

}
