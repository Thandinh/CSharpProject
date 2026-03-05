/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import bean.DanhMucMenuBean;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.NhanVien;
import view.HoaDonJPanel;
import view.KhachHangJPanel;
import view.NhanVienJPanel;
import view.PhimJPanel;
import view.SuatChieuJPanel;
import view.TrangChuJPanel;

/**
 *
 * @author Asus
 */
public class ChuyenManHinhController {

    private JPanel jpnView;
    private String kindSelected;
    private NhanVien nhanVien;

    private List<DanhMucMenuBean> list;

    public ChuyenManHinhController(JPanel jpnView, NhanVien nv) {
        this.jpnView = jpnView;
        
        this.nhanVien = nv;
    }

    public void setTrangChu(JPanel jpnItem, JLabel jlbItem) {
        kindSelected = "TrangChu";
        jpnItem.setBackground(new Color(0, 102, 102));
        jlbItem.setBackground(new Color(0, 102, 102));
        jpnView.removeAll();
        jpnView.setLayout(new BorderLayout());
        jpnView.add(new TrangChuJPanel());
        jpnView.validate();
        jpnView.repaint();
    }

    public void setEvent(List<DanhMucMenuBean> list) {
        this.list = list;
        for (DanhMucMenuBean item : list) {
            item.getJlbItem().addMouseListener(new LabelEvent(item.getKind(), item.getJlbItem(), item.getJpnItem()));
        }
    }

    class LabelEvent implements MouseListener {

        private JPanel node;
        private String kind;

        private JLabel jlbItem;
        private JPanel jpnItem;

        public LabelEvent(String kind, JLabel jlbItem, JPanel jpnItem) {
            this.kind = kind;
            this.jlbItem = jlbItem;
            this.jpnItem = jpnItem;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            switch (kind) {
                case "TrangChu":
                    node = new TrangChuJPanel();
                    break;
                case "NhanVien":
                    node = new NhanVienJPanel();
                    break;
                case "Phim":
                    node = new PhimJPanel();
                    break;
                case "SuatChieu":
                    node = new SuatChieuJPanel(nhanVien);
                    break;
                case "KhachHang":
                    node = new KhachHangJPanel();
                    break;
                case "HoaDon":
                    node = new HoaDonJPanel();
                    break;
                default:
                    node = new TrangChuJPanel();

            }

            jpnView.removeAll();
            jpnView.setLayout(new BorderLayout());
            jpnView.add(node);
            jpnView.validate();
            jpnView.repaint();
            setChangeBackground(kind);
        }

        @Override
        public void mousePressed(MouseEvent e) {
            kindSelected = kind;
            jpnItem.setBackground(new Color(0, 102, 102));
            jlbItem.setBackground(new Color(0, 102, 102));

        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            jpnItem.setBackground(new Color(0, 102, 102));
            jlbItem.setBackground(new Color(0, 102, 102));
        }

        @Override
        public void mouseExited(MouseEvent e) {
            if (!kindSelected.equalsIgnoreCase(kind)) {
                jpnItem.setBackground(new Color(0, 153, 153));
                jlbItem.setBackground(new Color(0, 153, 153));
            }
        }

    }

    public void setChangeBackground(String kind) {
        for (DanhMucMenuBean item : this.list) {
            if (item.getKind().equalsIgnoreCase(kind)) {
                item.getJlbItem().setBackground(new Color(0, 102, 102));
                item.getJpnItem().setBackground(new Color(0, 102, 102));
            } else {
                item.getJlbItem().setBackground(new Color(0, 153, 153));
                item.getJpnItem().setBackground(new Color(0, 153, 153));
            }
        }
    }
}
