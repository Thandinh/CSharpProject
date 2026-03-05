/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Time;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import model.Phim;
import model.PhongChieu;
import model.SuatChieu;

import service.PhimService;
import service.PhimServiceImpl;
import service.PhongChieuService;
import service.PhongChieuServiceImpl;
import service.SuatChieuService;
import service.SuatChieuServiceImpl;

/**
 *
 * @author Asus
 */
public class ThemSuatChieuController {
    
    private JDateChooser jdcNgayChieu;
    private JComboBox cbGio;
    private JComboBox cbPhut;
    private JComboBox cbGiay;
    private JComboBox cbPhongChieu;
    private JComboBox cbPhim;
    private JButton btnAdd;
    private JLabel jlbMsg;
    
    private PhimService phimService = null;
    private PhongChieuService phongChieuService = null;
    private SuatChieuService suatChieuService = null;
    
    public ThemSuatChieuController(JDateChooser jdcNgayChieu, JComboBox cbGio, JComboBox cbPhut, JComboBox cbGiay, JComboBox cbPhongChieu, JComboBox cbPhim, JButton btnAdd, JLabel jlbMsg) {
        this.jdcNgayChieu = jdcNgayChieu;
        this.cbGio = cbGio;
        this.cbPhut = cbPhut;
        this.cbGiay = cbGiay;
        this.cbPhongChieu = cbPhongChieu;
        this.cbPhim = cbPhim;
        this.btnAdd = btnAdd;
        this.jlbMsg = jlbMsg;
        this.phimService = new PhimServiceImpl();
        this.phongChieuService = new PhongChieuServiceImpl();
        this.suatChieuService = new SuatChieuServiceImpl();
        setComboPhimAndPhongChieu();
        setEven();
    }
    
    public void setComboPhimAndPhongChieu() {
        cbPhim.removeAllItems();
        cbPhongChieu.removeAllItems();
        List<Phim> pList = phimService.getList();
        if (pList != null) {
            for (Phim p : pList) {
                cbPhim.addItem(p);
            }
        }
        
        List<PhongChieu> pcList = phongChieuService.getList();
        if (pcList != null) {
            for (PhongChieu pc : pcList) {
                System.out.println(pc.toString());
                cbPhongChieu.addItem(pc);
            }
        }
    }
    
    public void setEven() {
        this.btnAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (!checkFormNull()) {
                        JOptionPane.showConfirmDialog(null, "Vui lòng nhập đầy đủ dữ liệu!");
                    } else {
                        SuatChieu sc = new SuatChieu();
                        sc.setNgayChieu(jdcNgayChieu.getDate());
                        String time = cbGio.getSelectedItem().toString() + ":" + cbPhut.getSelectedItem().toString() + ":" + cbGiay.getSelectedItem().toString();
                        sc.setGioBatDau((Time.valueOf(time)));
                        Phim phimSelected = (Phim) cbPhim.getSelectedItem();
                        System.out.println(phimSelected.getMaPhim() + " day la ma phim");
                        sc.setMaPhim(phimSelected.getMaPhim());
                        PhongChieu phongChieuSelected = (PhongChieu) cbPhongChieu.getSelectedItem();
                        System.out.println(phongChieuSelected.getMaPhong() + " Day la ma phong!");
                        sc.setMaPhong(phongChieuSelected.getMaPhong());
                        int result = JOptionPane.showConfirmDialog(null, "Bạn có muốn thêm dữ liệu?", "Thông báo", JOptionPane.YES_NO_OPTION);
                        if(result == JOptionPane.YES_OPTION) {
                            if(suatChieuService.insert(sc)) {
                                jlbMsg.setText("Thêm dữ liệu thành công!");
                                jlbMsg.setForeground(Color.BLUE);
                            } else {
                                jlbMsg.setText("Thêm dữ liệu không thành công!");
                                jlbMsg.setForeground(Color.RED);
                            }
                        }
                        
                    }
                } catch (Exception ex) {
                    JOptionPane.showConfirmDialog(null, "Dữ liệu không hợp lệ vui lòng kiểm tra lại!");
                }
            }
            
        });
    }
    
    public boolean checkFormNull() {
        if (jdcNgayChieu.getDate() == null) {
            System.out.println("Ngày chiếu chưa được chọn!");
            return false;
        }

        if (cbPhim.getSelectedItem() == null) {
            System.out.println("Chưa chọn phim!");
            return false;
        }

        if (cbPhongChieu.getSelectedItem() == null) {
            System.out.println("Chưa chọn phòng chiếu!");
            return false;
        }

        if (cbGio.getSelectedItem() == null || cbPhut.getSelectedItem() == null || cbGiay.getSelectedItem() == null) {
            System.out.println("Chưa chọn thời gian!");
            return false;
        }

        return true;
    }
}
