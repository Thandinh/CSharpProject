/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import model.DatVe;

/**
 *
 * @author Asus
 */
public interface DatVeDAO {
    public List<DatVe> getList();
//    public boolean insert(DatVe dv);
    public int insert(DatVe dv);
    public boolean delete(int maDatVe);
}
