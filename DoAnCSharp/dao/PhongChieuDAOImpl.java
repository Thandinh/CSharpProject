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
import model.PhongChieu;

/**
 *
 * @author Asus
 */
public class PhongChieuDAOImpl implements PhongChieuDAO {

    @Override
    public List<PhongChieu> getList() {
        String sql = "SELECT * FROM phongchieu";
        Connection con = DBConnect.getConnection();
        List<PhongChieu> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PhongChieu pc = new PhongChieu();
                pc.setMaPhong(rs.getString("ma_phong"));
                pc.setTenPhong(rs.getString("ten_phong"));
                System.out.println(rs.getString("ten_phong"));
                System.out.println(rs.getString("ma_phong"));
                list.add(pc);
            }
         
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
 

}
