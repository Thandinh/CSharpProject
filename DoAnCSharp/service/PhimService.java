/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import model.Phim;

/**
 *
 * @author Asus
 */
public interface PhimService {

    public List<Phim> getList();

    public boolean insertOrUpdate(Phim p);

    public boolean deleteByMaPhim(String maPhim);
    
    public List<Phim> locDuLieuTheLoaiQuocGia(String theLoai, String quocGia);
    
    public int countMovies();
    
}
