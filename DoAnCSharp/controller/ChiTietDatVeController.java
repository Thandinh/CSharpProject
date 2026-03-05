/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.ChiTietDatVe;
import model.KhachHang;
import model.NhanVien;
import service.ChiTietDatVeService;
import service.ChiTietDatVeServiceImpl;
import service.KhachHangService;
import service.KhachHangServiceImpl;
import service.NhanVienService;
import service.NhanVienServiceImpl;

/**
 *
 * @author Asus
 */
public class ChiTietDatVeController {

    private JPanel jpnView;
    private JLabel jlbNhanVien;
    private JLabel jlbKhachHang;
    private JLabel jlbThoiGian;
    private JLabel jlbTongTien;

    private NhanVienService nhanVienService = null;
    private KhachHangService khachHangService = null;
    private ChiTietDatVeService chiTietDatVeService = null;

    public ChiTietDatVeController(JPanel jpnView, JLabel jlbNhanVien, JLabel jlbKhachHang, JLabel jlbThoiGian, JLabel jlbTongTien) {
        this.jpnView = jpnView;
        this.jlbNhanVien = jlbNhanVien;
        this.jlbKhachHang = jlbKhachHang;
        this.jlbThoiGian = jlbThoiGian;
        this.jlbTongTien = jlbTongTien;

        nhanVienService = new NhanVienServiceImpl();
        khachHangService = new KhachHangServiceImpl();
    }

    public void setTable(int maDatVe) {
        chiTietDatVeService = new ChiTietDatVeServiceImpl();
        List<ChiTietDatVe> listItem = chiTietDatVeService.getListByMaDatVe(maDatVe);
        DefaultTableModel model = new DefaultTableModel();
        String[] columns = {"STT", "ID", "MÃ ĐẶT VÉ", "MÃ GHẾ", "MÃ PHÒNG", "GIÁ VÉ"};
        model.setColumnIdentifiers(columns);
        int rows = listItem.size();
        Object[] obj = null;
        ChiTietDatVe ctdv = null;
        for (int i = 0; i < rows; i++) {
            System.out.println("Đã vào");
            ctdv = new ChiTietDatVe();
            obj = new Object[columns.length];
            ctdv = listItem.get(i);
            obj[0] = i + 1;
            obj[1] = ctdv.getId();
            obj[2] = ctdv.getMaDatVe();
            obj[3] = ctdv.getMaGhe();
            obj[4] = ctdv.getMaPhong();
            obj[5] = (int) ctdv.getGiaVe() + "đ";
            model.addRow(obj);
        }

        JTable table = new JTable(model);

        table.getColumnModel().getColumn(0).setMaxWidth(60);
        table.getColumnModel().getColumn(0).setMinWidth(60);
        table.getColumnModel().getColumn(0).setPreferredWidth(60);

        table.getColumnModel().getColumn(1).setMaxWidth(0);
        table.getColumnModel().getColumn(1).setMinWidth(0);
        table.getColumnModel().getColumn(1).setPreferredWidth(0);

        table.getColumnModel().getColumn(2).setMaxWidth(90);
        table.getColumnModel().getColumn(2).setMinWidth(90);
        table.getColumnModel().getColumn(2).setPreferredWidth(90);

        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(90, 40));
        table.setRowHeight(40);
        table.validate();
        table.repaint();

        JScrollPane scroll = new JScrollPane();
        scroll.getViewport().add(table);
        scroll.setPreferredSize(new Dimension(jpnView.getWidth(), jpnView.getHeight()));
        jpnView.removeAll();
        jpnView.setLayout(new CardLayout());
        jpnView.add(scroll);
        jpnView.validate();
        jpnView.repaint();
    }

    public void setInfo(String maNv, String maKh, String gio, String ngay, double tongTien) {
        NhanVien nv = nhanVienService.findById(maNv);
        KhachHang kh = khachHangService.findById(maKh);
        if (nv != null) {
            jlbNhanVien.setText(maNv + " | " + nv.getHoTen());
        }
        if (kh != null) {
            jlbKhachHang.setText(kh.getHoTen() + " | " + kh.getSdt() + " | " + kh.getDiaChi());
        }
        jlbThoiGian.setText(gio + " " + ngay);
        jlbTongTien.setText((int) tongTien + "đ");
    }

}
