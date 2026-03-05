/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import model.NhanVien;

/**
 *
 * @author Asus
 */
public interface NhanVienService {

    public List<NhanVien> getList();

    public boolean insertOrUpdate(NhanVien nhanVien);

    public boolean delete(String maNhanVien);

    public NhanVien findById(String maNv);

    public NhanVien findByUsernameAndPassword(String tenTaiKhoan, String matKhau);
}
