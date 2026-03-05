/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import model.KhachHang;

/**
 *
 * @author Asus
 */
public interface KhachHangService {

    public List<KhachHang> getList();

    public boolean insertOrUpdate(KhachHang kh);

    public boolean delete(String maKH);

    public KhachHang findById(String maKh);

    public int countCustomers();
}
