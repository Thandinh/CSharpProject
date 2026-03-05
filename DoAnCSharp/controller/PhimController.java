/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.Phim;
import service.PhimService;
import service.PhimServiceImpl;

/**
 *
 * @author Asus
 */
public class PhimController {

    private JButton btnSubmit;
    private JTextField jtfMaPhim;
    private JTextField jtfTenPhim;
    private JComboBox cbTheLoai;
    private JTextField jtfDaoDien;
    private JTextField jtfQuocGia;
    private JTextField jtfNamPhatHanh;
    private JTextField jtfThoiLuong;
    private JTextArea jtaMoTa;
    private JLabel jlbMsg;

    private Phim phim = null;

    private PhimService phimService = null;

    public PhimController(JButton btnSubmit, JTextField jtfMaPhim, JTextField jtfTenPhim, JComboBox cbTheLoai, JTextField jtfDaoDien, JTextField jtfQuocGia, JTextField jtfNamPhatHanh, JTextField jtfThoiLuong, JTextArea jtaMoTa, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfMaPhim = jtfMaPhim;
        this.jtfTenPhim = jtfTenPhim;
        this.cbTheLoai = cbTheLoai;
        this.jtfDaoDien = jtfDaoDien;
        this.jtfQuocGia = jtfQuocGia;
        this.jtfNamPhatHanh = jtfNamPhatHanh;
        this.jtfThoiLuong = jtfThoiLuong;
        this.jtaMoTa = jtaMoTa;
        this.jlbMsg = jlbMsg;

        this.phimService = new PhimServiceImpl();
    }

//Hành động
//Tình cảm
//Hoạt hình
//Hài
//Kinh dị
//Hình sự
//Chiến tranh
//Khoa học viễn tưởng
//Phim tài liệu
    public void setView(Phim phim) {
        this.phim = phim;
        jtfMaPhim.setText(phim.getMaPhim());
        jtfTenPhim.setText(phim.getTenPhim());
        if (phim.getTheLoai() == null) {
            cbTheLoai.setSelectedIndex(0);
        } else {
            if (phim.getTheLoai().equalsIgnoreCase("Hành động")) {
                cbTheLoai.setSelectedIndex(0);
            } else if (phim.getTheLoai().equalsIgnoreCase("Tình cảm")) {
                cbTheLoai.setSelectedIndex(1);
            } else if (phim.getTheLoai().equalsIgnoreCase("Hoạt hình")) {
                cbTheLoai.setSelectedIndex(2);
            } else if (phim.getTheLoai().equalsIgnoreCase("Hài")) {
                cbTheLoai.setSelectedIndex(3);
            } else if (phim.getTheLoai().equalsIgnoreCase("Kinh dị")) {
                cbTheLoai.setSelectedIndex(4);
            } else if (phim.getTheLoai().equalsIgnoreCase("Hình sự")) {
                cbTheLoai.setSelectedIndex(5);
            } else if (phim.getTheLoai().equalsIgnoreCase("Chiến tranh")) {
                cbTheLoai.setSelectedIndex(6);
            } else if (phim.getTheLoai().equalsIgnoreCase("Khoa học viễn tưởng")) {
                cbTheLoai.setSelectedIndex(7);
            } else if (phim.getTheLoai().equalsIgnoreCase("Phim tài liệu")) {
                cbTheLoai.setSelectedIndex(8);
            }
        }
        jtfDaoDien.setText(phim.getDaoDien() != null ? phim.getDaoDien() : "");
        jtfQuocGia.setText(phim.getQuocGia() != null ? phim.getQuocGia() : "");
        jtfNamPhatHanh.setText(phim.getNamPhatHanh() + "");
        jtfThoiLuong.setText(phim.getThoiLuong() + "");
        jtaMoTa.setText(phim.getMoTa() != null ? phim.getMoTa() : "");

        if (!jtfMaPhim.getText().isEmpty()) {
            jtfMaPhim.setEnabled(false);
        } else {
            jtfMaPhim.setEnabled(true);
        }
    }

    public void setEven() {
        this.btnSubmit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (!checkFieldNull()) {
                        jlbMsg.setText("Vui lòng nhập dữ liệu bắt buộc!");
                        jlbMsg.setForeground(Color.RED);
                    } else {
                        phim.setMaPhim(jtfMaPhim.getText());
                        phim.setTenPhim(jtfTenPhim.getText());
                        phim.setTheLoai(cbTheLoai.getSelectedItem().toString());
                        phim.setDaoDien(jtfDaoDien.getText());
                        phim.setQuocGia(jtfQuocGia.getText());
                        phim.setNamPhatHanh(Integer.valueOf(jtfNamPhatHanh.getText()));
                        phim.setMoTa(jtaMoTa.getText());
                        phim.setThoiLuong(Integer.valueOf(jtfThoiLuong.getText()));
                        int result = JOptionPane.showConfirmDialog(null, "Bạn có muốn cập nhận dữ liệu không?", "Thông báo", JOptionPane.YES_NO_OPTION);
                        if (result == JOptionPane.YES_OPTION) {
                            if (phimService.insertOrUpdate(phim)) {
                                jlbMsg.setText("Xử lý cập nhật dữ liệu thành công!");
                                jlbMsg.setForeground(Color.BLUE);
                            } else {
                                jlbMsg.setText("Xử lý cập nhật dữ liệu không thành công!");
                                jlbMsg.setForeground(Color.RED);
                            }
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    jlbMsg.setText("Sai dữ liệu vui lòng kiểm tra lại!");
                    jlbMsg.setForeground(Color.RED);
                }
            }

        });
    }

    public boolean checkFieldNull() {
        if (jtfMaPhim.getText().trim().length() <= 0 || jtfTenPhim.getText().trim().length() <= 0 || jtfDaoDien.getText().trim().length() <= 0 || jtfQuocGia.getText().trim().length() <= 0 || jtfNamPhatHanh.getText().trim().length() <= 0 || jtfThoiLuong.getText().trim().length() <= 0) {
            return false;
        }
        return true;
    }

    
}
