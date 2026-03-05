/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.PhongChieuDAO;
import dao.PhongChieuDAOImpl;
import java.util.List;
import model.PhongChieu;

/**
 *
 * @author Asus
 */
public class PhongChieuServiceImpl implements PhongChieuService {

    private PhongChieuDAO phongChieuDAO = null;

    public PhongChieuServiceImpl() {
        phongChieuDAO = new PhongChieuDAOImpl();
    }

    @Override
    public List<PhongChieu> getList() {
        return phongChieuDAO.getList();
    }

}
