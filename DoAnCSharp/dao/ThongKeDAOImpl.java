/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.ThongKeDoanhThu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Asus
 */
public class ThongKeDAOImpl implements ThongKeDAO {

    @Override
    public List<ThongKeDoanhThu> getList(int year) {
        String sql = "SELECT MONTH(datve.ngay_dat) AS Thang, SUM(datve.tong_tien) AS Doanh_Thu FROM datve WHERE YEAR(datve.ngay_dat) = ? GROUP BY Thang ORDER BY Thang ASC";
        List<ThongKeDoanhThu> list = new ArrayList<>();

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, year);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ThongKeDoanhThu tk = new ThongKeDoanhThu();
                    tk.setThang(rs.getInt("Thang")); 
                    tk.setDoanhThu(rs.getDouble("Doanh_Thu"));
                    list.add(tk);
                }
                rs.close();
                con.close();
            }
        } catch (Exception e) {
            e.printStackTrace(); 
        }

        return list;
    }

    @Override
    public List<Integer> getYear() {
        String sql = "SELECT YEAR(datve.ngay_dat) AS  Year FROM `datve` GROUP BY Year ORDER BY Year DESC";
        List<Integer> list = null;

        try (Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            list = new ArrayList<>();
            while (rs.next()) {
                list.add(rs.getInt("Year"));
            }
            rs.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
