/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import bean.Ghe;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.ChiTietDatVe;
import model.DatVe;
import model.KhachHang;
import model.NhanVien;
import model.SuatChieuChiTiet;
import service.ChiTietDatVeService;
import service.ChiTietDatVeServiceImpl;
import service.DatVeService;
import service.DatVeServiceImpl;
import service.KhachHangService;
import service.KhachHangServiceImpl;

/**
 *
 * @author Asus
 */
public class DatVeController {

    private JPanel jpnGhe;
    private JLabel jlbTenPhim;
    private JLabel jlbDaoDien;
    private JLabel jlbThoiLuong;
    private JLabel jlbNgayChieu;
    private JLabel jlbGioBatDau;
    private JLabel jlbTenPhong;
    private JLabel jlbGhe;
    private JLabel jlbTongTien;

    private JTextField jtfHoTen;
    private JTextField jtfSDT;
    private JRadioButton jrdNam, jrdNu;
    private JTextArea jtaDiaChi;
    private JDateChooser jdcNgaySinh;

    private JButton btnThanhToan;
    private NhanVien nhanVien = null;
    private Ghe[][] dsGhe;

    private SuatChieuChiTiet suatChieu;

    private List<Ghe> listGheThanhToan = null;
    DatVeService datVeService = null;
    ChiTietDatVeService chiTietDatVeService = null;
    KhachHangService khachHangService = null;

    public DatVeController(JPanel jpnGhe, JLabel jlbTenPhim, JLabel jlbDaoDien, JLabel jlbThoiLuong, JLabel jlbNgayChieu, JLabel jlbGioBatDau, JLabel jlbTenPhong, JLabel jlbGhe, JLabel jlbTongTien, JButton btnThanhToan, Ghe[][] dsGhe, SuatChieuChiTiet suatChieu, JTextField jtfHoTen, JTextField jtfSDT, JRadioButton jrdNam, JRadioButton jrdNu, JTextArea jtaDiaChi, JDateChooser jdcNgaySinh) {
        this.jpnGhe = jpnGhe;
        this.jlbTenPhim = jlbTenPhim;
        this.jlbDaoDien = jlbDaoDien;
        this.jlbThoiLuong = jlbThoiLuong;
        this.jlbNgayChieu = jlbNgayChieu;
        this.jlbGioBatDau = jlbGioBatDau;
        this.jlbTenPhong = jlbTenPhong;
        this.jlbGhe = jlbGhe;
        this.jlbTongTien = jlbTongTien;
        this.btnThanhToan = btnThanhToan;
        this.dsGhe = dsGhe;
        this.suatChieu = suatChieu;

        this.jtfHoTen = jtfHoTen;
        this.jtfSDT = jtfSDT;
        this.jrdNam = jrdNam;
        this.jrdNu = jrdNu;
        this.jtaDiaChi = jtaDiaChi;
        this.jdcNgaySinh = jdcNgaySinh;

        datVeService = new DatVeServiceImpl();
        chiTietDatVeService = new ChiTietDatVeServiceImpl();
        khachHangService = new KhachHangServiceImpl();
    }

    public void setThongTin(NhanVien nv) {
        jlbTenPhim.setText(suatChieu.getTenPhim());
        jlbDaoDien.setText(suatChieu.getDaoDien());
        jlbThoiLuong.setText(suatChieu.getThoiLuong() + " Phút");
        jlbNgayChieu.setText(suatChieu.getNgayChieu().toString());
        jlbGioBatDau.setText(suatChieu.getGioBatDau().toString());
        jlbTenPhong.setText(suatChieu.getTenPhong());
        jlbTongTien.setText(tongTien() + "đ");
        jlbGhe.setText(gheDuocChon());
        
        this.nhanVien = nv;
    }

    public void loadGhe() {
        jpnGhe.removeAll();
        jpnGhe.setLayout(new GridLayout(6, 6, 5, 5));
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                Ghe ghe = dsGhe[i][j];
                // Xóa tất cả sự kiện cũ
                for (ActionListener al : ghe.getActionListeners()) {
                    ghe.removeActionListener(al);
                }
                // Thêm sự kiện mới
                ghe.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        changeBackgroundColor(e);
                        jlbTongTien.setText(tongTien() + "đ");
                        jlbGhe.setText(gheDuocChon());
                    }
                });
                jpnGhe.add(ghe);
            }
        }
        jpnGhe.revalidate();
        jpnGhe.repaint();
    }

    public void setEventThanhToan() {
        this.btnThanhToan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!checkThanhToan()) {
                    int result = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn bán vé?", "Thông báo", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        listGheThanhToan = new ArrayList<>();
                        for (int i = 0; i < 6; i++) {
                            for (int j = 0; j < 6; j++) {
                                if (dsGhe[i][j].getBackground().equals(Color.BLUE)) {
                                    listGheThanhToan.add(dsGhe[i][j]);
                                    dsGhe[i][j].setBackground(Color.red);
                                    dsGhe[i][j].setToolTipText("Ghế đã được đặt!");
                                    jlbTongTien.setText(tongTien() + "đ");
                                    jlbGhe.setText(gheDuocChon());
                                }
                            }
                        }

                        try {
                            updateChiTietHoaDon();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            System.out.println("Lỗi hóa đơn");

                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!");
                }
            }

        });
    }

    public void updateChiTietHoaDon() {
        if (listGheThanhToan != null && listGheThanhToan.size() > 0) {
            int soLuong = listGheThanhToan.size();
            String maKhachHang = updateKhachHang();
            int maDatVe = insertDatVe(maKhachHang);
            inHoaDon(String.valueOf(maDatVe));
            for (Ghe g : listGheThanhToan) {
                if (updateChiTietDatVe(maDatVe, g.getText(), g.getGia())) {
                    System.out.println("Thành công!");
                }
            }
        }
        listGheThanhToan = null;
    }

    public void inHoaDon(String maDatVe) {
        try {
            TaoHoaDonPDF pdfVe = new TaoHoaDonPDF(maDatVe, suatChieu, jtfHoTen.getText(), jtaDiaChi.getText(), jtfSDT.getText(), nhanVien, listGheThanhToan);
            if (pdfVe.createPDF()) {
                System.out.println("Xuất vé thành công!");
            } else {
                System.out.println("Xuất vé không thành công!");
            }
        } catch (MalformedURLException ex) {
            System.out.println("Lỗi xuất hóa đơn!");
            Logger.getLogger(DatVeController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void changeBackgroundColor(ActionEvent e) {
        if (e.getSource() instanceof Ghe) {
            Ghe ghe = (Ghe) e.getSource();
            if (ghe.getBackground().equals(ghe.getMauMacDinh())) {
                ghe.setBackground(Color.BLUE);
                ghe.setForeground(Color.WHITE);
            } else if (ghe.getBackground().equals(Color.BLUE)) {
                ghe.setBackground(ghe.getMauMacDinh());
                ghe.setForeground(Color.BLACK);
            }
            ghe.validate();
            ghe.repaint();
        }
    }

    public int tongTien() {
        int soTien = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (dsGhe[i][j].getBackground() == Color.BLUE) {
                    soTien += dsGhe[i][j].getGia();
                }
            }
        }
        return soTien;
    }

    public String gheDuocChon() {
        String s = "";
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (dsGhe[i][j].getBackground() == Color.BLUE) {
                    s += dsGhe[i][j].getText() + ", ";
                }
            }
        }
        return s.isEmpty() ? "" : s.substring(0, s.length() - 2);
    }

    public String updateKhachHang() {
        KhachHang khachHang = new KhachHang();
        khachHang.setSdt(jtfSDT.getText());
        khachHang.setHoTen(jtfHoTen.getText());
        khachHang.setGioiTinh(jrdNam.isSelected());
        khachHang.setNgaySinh(jdcNgaySinh.getDate());
        khachHang.setDiaChi(jtaDiaChi.getText() != null ? jtaDiaChi.getText() : "");
        if (khachHangService.insertOrUpdate(khachHang)) {
            System.out.println("Cập nhật dữ liệu khách hàng thành công!");
        }
        return khachHang.getSdt();
    }

    public int insertDatVe(String maKh) {
        DatVe dv = new DatVe();
        dv.setMaKhachHang(maKh);
        dv.setMaNhanVien(nhanVien.getMaNhanVien());
        dv.setMaSuatChieu(suatChieu.getMaSuatChieu());
        return datVeService.insert(dv);
    }

    public boolean updateChiTietDatVe(int maDatVe, String maGhe, double giaVe) {
        ChiTietDatVe chiTietDatVe = new ChiTietDatVe(0, maDatVe, maGhe, suatChieu.getMaPhong(), giaVe);
        return chiTietDatVeService.insert(chiTietDatVe);
    }

    public boolean checkThanhToan() {
        if (jtfHoTen.getText().isEmpty() || jtfSDT.getText().isEmpty() || jtaDiaChi.getText().isEmpty() || jdcNgaySinh.getDate().toString().isEmpty() || tongTien() == 0) {
            return true;
        }
        return false;
    }
}
