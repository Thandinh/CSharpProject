/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import bean.ThongKeDoanhThu;
import java.util.List;

/**
 *
 * @author Asus
 */
public interface ThongKeService {
    public List<ThongKeDoanhThu> getList(int year);
    public List<Integer> getYear();
}
