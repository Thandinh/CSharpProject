/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import model.SuatChieu;
import model.SuatChieuChiTiet;

/**
 *
 * @author Asus
 */
public interface SuatChieuService {

    public List<SuatChieuChiTiet> getList();

    public boolean insert(SuatChieu sc);

    public boolean delete(String maSuatChieu);

    public int countSuatChieu();
}
