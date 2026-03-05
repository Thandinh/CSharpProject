/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.SuatChieuDAO;
import dao.SuatChieuDAOImpl;
import java.util.List;
import model.SuatChieu;
import model.SuatChieuChiTiet;

/**
 *
 * @author Asus
 */
public class SuatChieuServiceImpl implements SuatChieuService {

    private SuatChieuDAO suatChieuDAO = null;

    public SuatChieuServiceImpl() {
        suatChieuDAO = new SuatChieuDAOImpl();
    }

    @Override
    public List<SuatChieuChiTiet> getList() {
        return suatChieuDAO.getList();
    }

    @Override
    public boolean insert(SuatChieu sc) {
        return suatChieuDAO.insert(sc);
    }

    @Override
    public boolean delete(String maSuatChieu) {
        return suatChieuDAO.delete(maSuatChieu);
    }

    @Override
    public int countSuatChieu() {
        return suatChieuDAO.countSuatChieu();
    }

}
