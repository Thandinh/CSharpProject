/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import model.ChiTietDatVe;

/**
 *
 * @author Asus
 */
public interface ChiTietDatVeService {

    public List<ChiTietDatVe> getListByMaDatVe(int maDatVe);

    public boolean insert(ChiTietDatVe chiTietDatVe);
}
