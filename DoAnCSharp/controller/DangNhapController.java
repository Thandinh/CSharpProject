/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.Color;
import java.awt.Dialog;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import model.NhanVien;
import service.NhanVienService;
import service.NhanVienServiceImpl;
import view.MainJFrame;

/**
 *
 * @author Asus
 */
public class DangNhapController {

    private Dialog dialog;
    private JTextField jtfUsername;
    private JPasswordField jpfPassword;
    private JButton submitBtn;
    private JLabel jlbMsg;

    private NhanVienService nhanVienService = null;

    public DangNhapController(Dialog dialog, JTextField jtfUsername, JPasswordField jpfPassword, JButton submitBtn, JLabel jlbMsg) {
        this.dialog = dialog;
        this.jtfUsername = jtfUsername;
        this.jpfPassword = jpfPassword;
        this.submitBtn = submitBtn;
        this.jlbMsg = jlbMsg;

        this.nhanVienService = new NhanVienServiceImpl();
    }

    public void setEvent() {
        this.submitBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {

                    String username = jtfUsername.getText().trim();
                    String password = new String(jpfPassword.getPassword()).trim();
                    if (username.isEmpty() || password.isEmpty()) {
                        jlbMsg.setText("Vui lòng nhập dữ liệu bắt buộc!");
                        jlbMsg.setForeground(Color.RED);
                    } else {
                        NhanVien nv = nhanVienService.findByUsernameAndPassword(username, password);
                        if (nv == null) {
                            jlbMsg.setText("Tên tài khoản hoặc mật khẩu không đúng!");
                            jlbMsg.setForeground(Color.RED);
                        } else {
                            if (!nv.isTinhTrang()) {
                                jlbMsg.setText("Tài khoản tạm khóa!");
                                jlbMsg.setForeground(Color.RED);
                            } else {
                                dialog.dispose();
                                MainJFrame main = new MainJFrame(nv);
                                main.setVisible(true);
                            }
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

        });
    }
}
