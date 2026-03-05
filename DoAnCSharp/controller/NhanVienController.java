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
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.NhanVien;
import service.NhanVienService;
import service.NhanVienServiceImpl;

/**
 *
 * @author Asus
 */
public class NhanVienController {

    private JButton btnSubmit;
    private JTextField txtMaNhanVien;
    private JTextField txtHoTen;
    private JRadioButton rbtNam;
    private JRadioButton rbtNu;
    private JTextField txtSDT;
    private JComboBox comboChucVu;
    private JDateChooser txtNgaySinh;
    private JTextArea txtDiaChi;
    private JTextField txtTenTaiKhoan;
    private JTextField txtMatKhau;
    private JCheckBox checkBoxTinhTrang;
    private JLabel jlbMsg;
    
    
    private NhanVien nhanVien = null;

    private NhanVienService nhanVienService = null;

    public NhanVienController(JButton btnSubmit, JTextField txtMaNhanVien, JTextField txtHoTen, JRadioButton rbtNam, JRadioButton rbtNu, JTextField txtSDT, JComboBox comboChucVu, JDateChooser txtNgaySinh, JTextArea txtDiaChi, JTextField txtTenTaiKhoan, JTextField txtMatKhau, JCheckBox checkBoxTinhTrang, JLabel jlbMsg) {
        this.btnSubmit = btnSubmit;
        this.txtMaNhanVien = txtMaNhanVien;
        this.txtHoTen = txtHoTen;
        this.rbtNam = rbtNam;
        this.rbtNu = rbtNu;
        this.txtSDT = txtSDT;
        this.comboChucVu = comboChucVu;
        this.txtNgaySinh = txtNgaySinh;
        this.txtDiaChi = txtDiaChi;
        this.txtTenTaiKhoan = txtTenTaiKhoan;
        this.txtMatKhau = txtMatKhau;
        this.checkBoxTinhTrang = checkBoxTinhTrang;
        this.jlbMsg = jlbMsg;
        
        this.nhanVienService = new NhanVienServiceImpl();
    }

    public void setView(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
        txtMaNhanVien.setText(nhanVien.getMaNhanVien());
        txtHoTen.setText(nhanVien.getHoTen());
        if (nhanVien.isGioiTinh()) {
            rbtNam.setSelected(true);
            rbtNu.setSelected(false);
        } else {
            rbtNam.setSelected(false);
            rbtNu.setSelected(true);
        }
        txtSDT.setText(nhanVien.getSdt());
        if (nhanVien.getChucVu() == null) {
            comboChucVu.setSelectedIndex(0);
        } else {
            if (nhanVien.getChucVu().equalsIgnoreCase("Nhân Viên")) {
                comboChucVu.setSelectedIndex(0);
            } else {
                comboChucVu.setSelectedIndex(1);
            }
        }
        txtNgaySinh.setDate(nhanVien.getNgaySinh());
        txtDiaChi.setText(nhanVien.getDiaChi());
        txtTenTaiKhoan.setText(nhanVien.getTenTaiKhoan());
        txtMatKhau.setText(nhanVien.getMatKhau());
        checkBoxTinhTrang.setSelected(nhanVien.isTinhTrang());
        
        if(!txtMaNhanVien.getText().isEmpty()) {
            txtMaNhanVien.setEnabled(false);
        } else {
            txtMaNhanVien.setEnabled(true);
        }
        
    }

    public void setEvent() {
        this.btnSubmit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (txtMaNhanVien.getText().trim().length() <= 0 || txtHoTen.getText().trim().length() <= 0) {
                        jlbMsg.setText("Vui lòng nhập dữ liệu bắt buộc!");
                        jlbMsg.setForeground(Color.RED);
                    } else {
                        nhanVien.setMaNhanVien(txtMaNhanVien.getText().trim());
                        nhanVien.setHoTen(txtHoTen.getText().trim());
                        nhanVien.setGioiTinh(rbtNam.isSelected());
                        nhanVien.setSdt(txtSDT.getText() != null ? txtSDT.getText().trim() : "");
                        nhanVien.setChucVu(comboChucVu.getSelectedItem().toString());
                        nhanVien.setNgaySinh(txtNgaySinh.getDate());
                        nhanVien.setDiaChi(txtDiaChi.getText() != null ? txtDiaChi.getText().trim() : "");
                        nhanVien.setTenTaiKhoan(txtTenTaiKhoan.getText() != null ? txtTenTaiKhoan.getText().trim() : "");
                        nhanVien.setMatKhau(txtMatKhau.getText() != null ? txtMatKhau.getText().trim() : "");
                        nhanVien.setTinhTrang(checkBoxTinhTrang.isSelected());
                        int result = JOptionPane.showConfirmDialog(null, "Bạn có muốn cập nhận dữ liệu không?", "Thông báo", JOptionPane.YES_NO_OPTION);
                        if (result == JOptionPane.YES_OPTION) {
                            if (nhanVienService.insertOrUpdate(nhanVien)) {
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
