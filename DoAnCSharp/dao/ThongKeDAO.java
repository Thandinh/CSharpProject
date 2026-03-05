/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.ThongKeDoanhThu;
import java.util.List;

/**
 *
 * @author Asus
 */
public interface ThongKeDAO {
    public List<ThongKeDoanhThu> getList(int year);

    public List<Integer> getYear();
}
