/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.PhimDAO;
import dao.PhimDAOImpl;
import java.util.List;
import model.Phim;

/**
 *
 * @author Asus
 */
public class PhimServiceImpl implements PhimService {

    private PhimDAO phimDAO = null;

    public PhimServiceImpl() {
        phimDAO = new PhimDAOImpl();
    }

    @Override
    public List<Phim> getList() {
        return phimDAO.getList();
    }

    @Override
    public boolean insertOrUpdate(Phim p) {
        return phimDAO.insertOrUpdate(p);
    }

    @Override
    public boolean deleteByMaPhim(String maPhim) {
        return phimDAO.deleteByMaPhim(maPhim);
    }

    @Override
    public List<Phim> locDuLieuTheLoaiQuocGia(String theLoai, String quocGia) {
        return phimDAO.locDuLieuTheLoaiQuocGia(theLoai, quocGia);
    }

    @Override
    public int countMovies() {
        return phimDAO.countMovies();
    }

}
