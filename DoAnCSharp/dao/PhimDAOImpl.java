/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Phim;

/**
 *
 * @author Asus
 */
public class PhimDAOImpl implements PhimDAO {

    @Override
    public List<Phim> getList() {
        String sql = "SELECT * FROM phim";
        Connection con = DBConnect.getConnection();
        List<Phim> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Phim phim = new Phim();
                phim.setMaPhim(rs.getString("ma_phim"));
                phim.setTenPhim(rs.getString("ten_phim"));
                phim.setTheLoai(rs.getString("the_loai"));
                phim.setDaoDien(rs.getString("dao_dien"));
                phim.setQuocGia(rs.getString("quoc_gia"));
                phim.setNamPhatHanh(rs.getInt("nam_phat_hanh"));
                phim.setMoTa(rs.getString("mo_ta"));
                phim.setThoiLuong(rs.getInt("thoi_luong"));
                list.add(phim);
            }
            rs.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean insertOrUpdate(Phim p) {
        String sql = "INSERT INTO phim(ma_phim, ten_phim, the_loai, dao_dien, quoc_gia, nam_phat_hanh, mo_ta, thoi_luong) "
                + "VALUES(?, ?, ?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE ten_phim = VALUES(ten_phim), the_loai = VALUES(the_loai), dao_dien = VALUES(dao_dien), "
                + "quoc_gia = VALUES(quoc_gia), nam_phat_hanh = VALUES(nam_phat_hanh), mo_ta = VALUES(mo_ta), thoi_luong = VALUES(thoi_luong);";

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            // Set giá trị cho các tham số
            ps.setString(1, p.getMaPhim());
            ps.setString(2, p.getTenPhim());
            ps.setString(3, p.getTheLoai());
            ps.setString(4, p.getDaoDien());
            ps.setString(5, p.getQuocGia());
            ps.setInt(6, p.getNamPhatHanh());
            ps.setString(7, p.getMoTa());
            ps.setInt(8, p.getThoiLuong());

            // Thực thi câu lệnh
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteByMaPhim(String maPhim) {
        String sql = "DELETE FROM phim WHERE ma_phim = ?"; // Câu lệnh SQL để xóa dòng

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maPhim);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Phim> locDuLieuTheLoaiQuocGia(String theLoai, String quocGia) {
        String sql = "SELECT * FROM phim WHERE the_loai LIKE ? AND quoc_gia LIKE ?";
        List<Phim> list = new ArrayList<>();

        try {
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + theLoai + "%");
            ps.setString(2, "%" + quocGia + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Phim p = new Phim();
                p.setMaPhim(rs.getString("ma_phim"));
                p.setTenPhim(rs.getString("ten_phim"));
                p.setTheLoai(rs.getString("the_loai"));
                p.setDaoDien(rs.getString("dao_dien"));
                p.setQuocGia(rs.getString("quoc_gia"));
                p.setNamPhatHanh(rs.getInt("nam_phat_hanh"));
                p.setMoTa(rs.getString("mo_ta"));
                p.setThoiLuong(rs.getInt("thoi_luong"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int countMovies() {
        String sql = "SELECT COUNT(*) FROM phim";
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
