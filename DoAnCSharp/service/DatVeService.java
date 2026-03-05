/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import model.DatVe;

/**
 *
 * @author Asus
 */
public interface DatVeService {

    public List<DatVe> getList();

    public int insert(DatVe dv);

    public boolean delete(int maDatVe);
}
