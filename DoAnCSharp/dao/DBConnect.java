/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Asus
 */
public class DBConnect {

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_rapchieuphimswing", "root", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    public static void main(String[] args) {
        Connection con = DBConnect.getConnection();
        try {
            if (con != null) {
                System.out.println("Kết nối " + con.getMetaData().getDatabaseProductName() + " thành công!");
            } else {
                System.err.println("Lỗi!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
