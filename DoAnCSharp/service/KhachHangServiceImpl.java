/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.KhachHangDAO;
import dao.KhachHangDAOImpl;
import java.util.List;
import model.KhachHang;

/**
 *
 * @author Asus
 */
public class KhachHangServiceImpl implements KhachHangService {

    private KhachHangDAO khachHangDAO = null;

    public KhachHangServiceImpl() {
        khachHangDAO = new KhachHangDAOImpl();
    }

    @Override
    public List<KhachHang> getList() {
        return khachHangDAO.getList();
    }

    @Override
    public boolean insertOrUpdate(KhachHang kh) {
        return khachHangDAO.insertOrUpdate(kh);
    }

    @Override
    public boolean delete(String maKH) {
        return khachHangDAO.delete(maKH);
    }

    @Override
    public KhachHang findById(String maKh) {
        return khachHangDAO.findById(maKh);
    }

    @Override
    public int countCustomers() {
        return khachHangDAO.countCustomers();
    }

}
