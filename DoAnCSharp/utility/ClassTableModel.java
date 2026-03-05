/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import model.DatVe;
import model.KhachHang;
import model.NhanVien;
import model.Phim;
import model.SuatChieuChiTiet;

/**
 *
 * @author Asus
 */
public class ClassTableModel {

    public DefaultTableModel setTableNhanVien(List<NhanVien> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 9 ? Boolean.class : String.class;
            }

        };

        dtm.setColumnIdentifiers(listColumn);

        int cols = listColumn.length;
        int rows = listItem.size();
        Object obj[];
        NhanVien nv = null;
        for (int i = 0; i < rows; i++) {
            nv = listItem.get(i);
            obj = new Object[cols];
            obj[0] = nv.getMaNhanVien();
            obj[1] = nv.getHoTen();
            obj[2] = nv.isGioiTinh() ? "Nam" : "Nữ";
            obj[3] = nv.getChucVu();
            obj[4] = nv.getNgaySinh();
            obj[5] = nv.getSdt();
            obj[6] = nv.getDiaChi();
            obj[7] = nv.getTenTaiKhoan();
            obj[8] = nv.getMatKhau();
            obj[9] = nv.isTinhTrang();
            dtm.addRow(obj);
        }
        return dtm;
    }

    public DefaultTableModel setTablePhim(List<Phim> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };
        dtm.setColumnIdentifiers(listColumn);
        int cols = listColumn.length;
        int rows = listItem.size();
        Object obj[];
        Phim p = null;
        for (int i = 0; i < rows; i++) {
            p = listItem.get(i);
            obj = new Object[cols];
            obj[0] = p.getMaPhim();
            obj[1] = p.getTenPhim();
            obj[2] = p.getTheLoai();
            obj[3] = p.getDaoDien();
            obj[4] = p.getQuocGia();
            obj[5] = p.getNamPhatHanh();
            obj[6] = p.getMoTa();
            obj[7] = p.getThoiLuong();
            dtm.addRow(obj);
        }
        return dtm;
    }

    public DefaultTableModel setTableSuatChieu(List<SuatChieuChiTiet> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        dtm.setColumnIdentifiers(listColumn);
        int cols = listColumn.length;
        int rows = listItem.size();
        Object obj[];
        SuatChieuChiTiet sc = null;
        for (int i = 0; i < rows; i++) {
            sc = listItem.get(i);
            obj = new Object[cols];
            obj[0] = sc.getMaSuatChieu();
            obj[1] = sc.getNgayChieu();
            obj[2] = sc.getGioBatDau();
            obj[3] = sc.getMaPhim();
            obj[4] = sc.getTenPhim();
            obj[5] = sc.getDaoDien();
            obj[6] = sc.getThoiLuong();
            obj[7] = sc.getMoTa();
            obj[8] = sc.getMaPhong();
            obj[9] = sc.getTenPhong();
            dtm.addRow(obj);
        }

        return dtm;
    }

    public DefaultTableModel setTableKhachHang(List<KhachHang> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };

        dtm.setColumnIdentifiers(listColumn);
        int cols = listColumn.length;
        int rows = listItem.size();
        Object obj[];
        KhachHang kh = null;
        for (int i = 0; i < rows; i++) {
            kh = listItem.get(i);
            obj = new Object[cols];
            obj[0] = i + 1;
            obj[1] = kh.getHoTen();
            obj[2] = kh.getSdt();
            obj[3] = kh.isGioiTinh() ? "Nam" : "Nữ";
            obj[4] = kh.getNgaySinh();
            obj[5] = kh.getDiaChi();
            dtm.addRow(obj);
        }
        return dtm;
    }

    public DefaultTableModel setTableHoaDon(List<DatVe> listItem, String[] listColumn) {
        DefaultTableModel dtm = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };
        dtm.setColumnIdentifiers(listColumn);
        int rows = listItem.size();
        int cols = listColumn.length;
        
        Object obj[];
        DatVe dv = null;
        for(int i = 0; i < rows; i++) {
            dv = listItem.get(i);
            obj = new Object[cols];
            obj[0] = dv.getMaDatVe();
            obj[1] = dv.getMaNhanVien();
            obj[2] = dv.getMaKhachHang();
            obj[3] = dv.getMaSuatChieu();
            obj[4] = dv.getGioDat();
            obj[5] = dv.getNgayDat();
            String tongTien = (int) dv.getTongTien() + "đ";
            obj[6] = tongTien;
            dtm.addRow(obj);
        }
        return dtm;
    }
}
