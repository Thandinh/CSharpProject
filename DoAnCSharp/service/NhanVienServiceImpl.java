/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.NhanVienDAO;
import dao.NhanVienDAOImpl;
import java.util.List;
import model.NhanVien;

/**
 *
 * @author Asus
 */
public class NhanVienServiceImpl implements NhanVienService {

    private NhanVienDAO nhanVienDAO = null;

    public NhanVienServiceImpl() {
        nhanVienDAO = new NhanVienDAOImpl();
    }

    @Override
    public List<NhanVien> getList() {
        return nhanVienDAO.getList();
    }

    @Override
    public boolean insertOrUpdate(NhanVien nhanVien) {
        return nhanVienDAO.insertOrUpdate(nhanVien);
    }

    @Override
    public boolean delete(String maNhanVien) {
        return nhanVienDAO.delete(maNhanVien);
    }

    @Override
    public NhanVien findById(String maNv) {
        return nhanVienDAO.findById(maNv);
    }

    @Override
    public NhanVien findByUsernameAndPassword(String tenTaiKhoan, String matKhau) {
        return nhanVienDAO.findByUsernameAndPassword(tenTaiKhoan, matKhau);
    }

}
