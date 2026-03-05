/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import bean.Ghe;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import model.NhanVien;
import model.SuatChieuChiTiet;
import service.SuatChieuService;
import service.SuatChieuServiceImpl;
import utility.ClassTableModel;
import view.DatVeJDialog;
import view.ThemSuatChieuJDialog;

/**
 *
 * @author Asus
 */
public class QuanLySuatChieuController {

    private JPanel jpnView;
    private JButton btnAdd;
    private JButton btnDelete;
    private JTextField jtfSearch;
    private JComboBox cbPhongChieu;
    private NhanVien nhanVien;

    private SuatChieuService suatChieuService = null;

    private final String[] COLUMNS = {"MÃ", "NGÀY CHIẾU", "GIỜ BẮT ĐẦU", "MÃ PHIM", "TÊN PHIM", "ĐẠO DIỄN", "THỜI LƯỢNG", "MÔ TẢ", "MÃ PHÒNG", "TÊN PHÒNG"};
    private JTable table = null;
    private TableRowSorter<TableModel> rowSorter;

    private List<Ghe[][]> listDSGhe;

    public QuanLySuatChieuController(JPanel jpnView, JButton btnAdd, JButton btnDelete, JComboBox cbPhongChieu, JTextField jtfSearch, NhanVien nv) {
        this.jpnView = jpnView;
        this.btnAdd = btnAdd;
        this.btnDelete = btnDelete;
        this.cbPhongChieu = cbPhongChieu;
        this.jtfSearch = jtfSearch;
        this.nhanVien = nv;
        
        this.suatChieuService = new SuatChieuServiceImpl();
    }

    public void setDataToTable() {
        List<SuatChieuChiTiet> listItem = suatChieuService.getList();
        DefaultTableModel model = new ClassTableModel().setTableSuatChieu(listItem, COLUMNS);
        table = new JTable(model);
        rowSorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(rowSorter);

        jtfSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                String text = jtfSearch.getText();
                if (text.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                String text = jtfSearch.getText();
                if (text.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }

        });

        khoiTaoCacDSGhe();

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int selectedRowIndex = table.getSelectedRow();
                    selectedRowIndex = table.convertRowIndexToModel(selectedRowIndex);
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    SuatChieuChiTiet sc = new SuatChieuChiTiet();
//                "MÃ", "NGÀY CHIẾU", "GIỜ BẮT ĐẦU", "MÃ PHIM", "TÊN PHIM", "ĐẠO DIỄN", "THỜI LƯỢNG", "MÔ TẢ", "MÃ PHÒNG", "TÊN PHÒNG"
                    sc.setMaSuatChieu(Integer.valueOf(model.getValueAt(selectedRowIndex, 0).toString().trim()));
                    sc.setNgayChieu((Date) model.getValueAt(selectedRowIndex, 1));
                    sc.setGioBatDau((Time) model.getValueAt(selectedRowIndex, 2));
                    sc.setMaPhim(model.getValueAt(selectedRowIndex, 3).toString());
                    sc.setTenPhim(model.getValueAt(selectedRowIndex, 4).toString());
                    sc.setDaoDien(model.getValueAt(selectedRowIndex, 5).toString());
                    sc.setThoiLuong(Integer.valueOf(model.getValueAt(selectedRowIndex, 6).toString()));
                    sc.setMoTa(model.getValueAt(selectedRowIndex, 7).toString());
                    sc.setMaPhong(model.getValueAt(selectedRowIndex, 8).toString());
                    sc.setTenPhong(model.getValueAt(selectedRowIndex, 9).toString());
                    new DatVeJDialog(null, true, listDSGhe.get(selectedRowIndex), sc, nhanVien).setVisible(true);
                }
            }

        });

        table.getColumnModel().getColumn(3).setMaxWidth(0);
        table.getColumnModel().getColumn(3).setMinWidth(0);
        table.getColumnModel().getColumn(3).setPreferredWidth(0);

        table.getColumnModel().getColumn(7).setMaxWidth(0);
        table.getColumnModel().getColumn(7).setMinWidth(0);
        table.getColumnModel().getColumn(7).setPreferredWidth(0);

        table.getColumnModel().getColumn(8).setMaxWidth(0);
        table.getColumnModel().getColumn(8).setMinWidth(0);
        table.getColumnModel().getColumn(8).setPreferredWidth(0);

        table.getColumnModel().getColumn(0).setMaxWidth(80);
        table.getColumnModel().getColumn(0).setMinWidth(80);
        table.getColumnModel().getColumn(0).setPreferredWidth(80);

        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setPreferredSize(new Dimension(100, 50));
        table.setRowHeight(50);
        table.validate();
        table.repaint();

        JScrollPane scroll = new JScrollPane();
        scroll.getViewport().add(table);
        scroll.setPreferredSize(new Dimension(1350, 400));
        jpnView.setLayout(new CardLayout());
        jpnView.add(scroll);
        jpnView.validate();
        jpnView.repaint();
    }

    public void setEvent() {
        this.btnAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new ThemSuatChieuJDialog(null, true).setVisible(true);
            }
            
        });
        this.btnDelete.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = -1;
                selectedRow = table.getSelectedRow();
                selectedRow = table.convertRowIndexToModel(selectedRow);
                if (selectedRow >= 0) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    String maSuatChieu = model.getValueAt(selectedRow, 0).toString();
                    int result = JOptionPane.showConfirmDialog(jpnView, "Bạn có muốn xóa suất chiếu có mã " + maSuatChieu + "?", "Xóa", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        if (suatChieuService.delete(maSuatChieu)) {
                            JOptionPane.showMessageDialog(jpnView, "Đã xóa nhân viên có mã " + maSuatChieu + " thành công!");
                            jpnView.removeAll();
                            setDataToTable();
                        } else {
                            JOptionPane.showMessageDialog(jpnView, "Xóa không thành công!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(jpnView, "Vui lòng chọn vào suất chiếu bạn muốn xóa!");
                }
            }
            
        });
        this.cbPhongChieu.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (cbPhongChieu.getSelectedItem().toString().equalsIgnoreCase("Phòng số 1")) {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + "Phòng số 1"));
                } else if (cbPhongChieu.getSelectedItem().toString().equalsIgnoreCase("Phòng số 2")) {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + "Phòng số 2"));
                } else if (cbPhongChieu.getSelectedItem().toString().equalsIgnoreCase("Phòng số 3")) {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + "Phòng số 3"));
                } else {
                     rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"));
                }
            }

        });
    }

    public void khoiTaoCacDSGhe() {
        listDSGhe = new ArrayList<>();

        String[] tienToTenGhe = {"A", "B", "C", "D", "E", "F"};

        for (int k = 0; k < table.getRowCount(); k++) {
            Ghe[][] dsGhe = new Ghe[6][6];
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 6; j++) {
                    Ghe ghe = new Ghe();
                    ghe.setText(tienToTenGhe[i] + (j + 1));
                    if (i == 0) {
                        ghe.setMauMacDinh(new Color(255, 218, 185));
                        ghe.setGia(25000);
                    } else if (i == 1) {
                        ghe.setMauMacDinh(new Color(189, 183, 107));
                        ghe.setGia(30000);
                    } else if (i == 2) {
                        ghe.setMauMacDinh(new Color(221, 160, 221));
                        ghe.setGia(35000);
                    } else if (i == 3) {
                        ghe.setMauMacDinh(new Color(144, 238, 144));
                        ghe.setGia(40000);
                    } else if (i == 4) {
                        ghe.setMauMacDinh(new Color(143, 188, 143));
                        ghe.setGia(50000);
                    } else if (i == 5) {
                        ghe.setMauMacDinh(new Color(176, 196, 222));
                        ghe.setGia(45000);
                    }
                    ghe.setBackground(ghe.getMauMacDinh());
                    ghe.setToolTipText("Giá " + ghe.getGia() + " đ");
                    UIManager.put("ToolTip.font", new Font("Arial", Font.BOLD, 16));
                    dsGhe[i][j] = ghe;
                }
            }
            listDSGhe.add(dsGhe);
        }
    }
}
