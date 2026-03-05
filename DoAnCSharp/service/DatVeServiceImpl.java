/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.DatVeDAO;
import dao.DatVeDAOImpl;
import java.util.List;
import model.DatVe;

/**
 *
 * @author Asus
 */
public class DatVeServiceImpl implements DatVeService {

    private DatVeDAO datVeDAO = null;

    public DatVeServiceImpl() {
        datVeDAO = new DatVeDAOImpl();
    }

    @Override
    public List<DatVe> getList() {
        return datVeDAO.getList();
    }

    @Override
    public boolean delete(int maDatVe) {
        return datVeDAO.delete(maDatVe);
    }

    @Override
    public int insert(DatVe dv) {
        return datVeDAO.insert(dv);
    }

}
