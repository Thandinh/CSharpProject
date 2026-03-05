/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.ChiTietDatVeDAO;
import dao.ChiTietDatVeDAOImpl;
import java.util.List;
import model.ChiTietDatVe;

/**
 *
 * @author Asus
 */
public class ChiTietDatVeServiceImpl implements ChiTietDatVeService {

    private ChiTietDatVeDAO chiTietDatVeDAO = null;

    public ChiTietDatVeServiceImpl() {
        chiTietDatVeDAO = new ChiTietDatVeDAOImpl();
    }

    @Override
    public List<ChiTietDatVe> getListByMaDatVe(int maDatVe) {
        return chiTietDatVeDAO.getListByMaDatVe(maDatVe);
    }

    @Override
    public boolean insert(ChiTietDatVe chiTietDatVe) {
        return chiTietDatVeDAO.insert(chiTietDatVe);
    }

}
