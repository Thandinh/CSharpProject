/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.KhachHang;
import service.KhachHangService;
import service.KhachHangServiceImpl;

/**
 *
 * @author Asus
 */
public class KhachHangController {

    private JButton btnSubmit;
    private JTextField jtfSdt;
    private JTextField jtfHoTen;
    private JRadioButton rdbNam, rdbNu;
    private JDateChooser jdcNgaySinh;
    private JTextArea jtaDiaChi;
    private JLabel jlbMsg;

    private KhachHang khachHang = null;

    private KhachHangService khachHangService = null;

    public KhachHangController(JButton btnSubmit, JTextField jtfSdt, JTextField jtfHoTen, JRadioButton rdbNam, JRadioButton rdbNu, JDateChooser jdcNgaySinh, JTextArea jtaDiaChi, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.jtfSdt = jtfSdt;
        this.jtfHoTen = jtfHoTen;
        this.rdbNam = rdbNam;
        this.rdbNu = rdbNu;
        this.jdcNgaySinh = jdcNgaySinh;
        this.jtaDiaChi = jtaDiaChi;
        this.jlbMsg = jlbMsg;

        khachHangService = new KhachHangServiceImpl();
    }

    public void setView(KhachHang kh) {
        this.khachHang = kh;
        jtfSdt.setText(kh.getSdt());
        jtfHoTen.setText(kh.getHoTen());
        if (kh.isGioiTinh()) {
            rdbNam.setSelected(true);
            rdbNu.setSelected(false);
        } else {
            rdbNam.setSelected(false);
            rdbNu.setSelected(true);
        }
        jdcNgaySinh.setDate(kh.getNgaySinh());
        jtaDiaChi.setText(kh.getDiaChi());

        if (!jtfSdt.getText().isEmpty()) {
            jtfSdt.setEditable(false);
        } else {
            jtfSdt.setEditable(true);
        }
    }

    public void setEvent() {
        this.btnSubmit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (jtfSdt.getText().isEmpty() || jtfHoTen.getText().isEmpty() || jdcNgaySinh.getDate().toString().isEmpty()) {
                        jlbMsg.setText("Vui lòng nhập dữ liệu bắt buộc!");
                        jlbMsg.setForeground(Color.RED);
                    } else {
                        khachHang.setSdt(jtfSdt.getText());
                        khachHang.setHoTen(jtfHoTen.getText());
                        khachHang.setGioiTinh(rdbNam.isSelected());
                        khachHang.setNgaySinh(jdcNgaySinh.getDate());
                        khachHang.setDiaChi(jtaDiaChi.getText() != null ? jtaDiaChi.getText() : "");
                        int result = JOptionPane.showConfirmDialog(null, "Bạn có muốn cập nhận dữ liệu không?", "Thông báo", JOptionPane.YES_NO_OPTION);
                        if (result == JOptionPane.YES_OPTION) {
                            if (khachHangService.insertOrUpdate(khachHang)) {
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
                    jlbMsg.setText("Sai dữ liệu, vui lòng kiểm tra lại!");
                    jlbMsg.setForeground(Color.RED);
                }
            }

        });
    }
}
