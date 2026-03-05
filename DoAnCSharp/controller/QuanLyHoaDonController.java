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
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import model.DatVe;
import service.DatVeService;
import service.DatVeServiceImpl;
import utility.ClassTableModel;
import view.ChiTietHoaDonJDialog;

/**
 *
 * @author Asus
 */
public class QuanLyHoaDonController {

    private JPanel jpnView;
    private JTextField jtfSearch;
    private JButton deleteBtn;

    private DatVeService datVeService = null;

    private final String[] COLUMNS = {"MÃ ĐẶT VÉ", "MÃ NV BÁN VÉ", "Mã KHÁCH HÀNG", "MÃ SUẤT CHIẾU", "GIỜ", "NGÀY", "TỔNG TIỀN"};

    private JTable table = null;
    private TableRowSorter<TableModel> rowSorter = null;

    public QuanLyHoaDonController(JPanel jpnView, JTextField jtfSearch, JButton deleteBtn) {
        this.jpnView = jpnView;
        this.jtfSearch = jtfSearch;
        this.deleteBtn = deleteBtn;
        datVeService = new DatVeServiceImpl();
    }

    public void setDataToTable() {
        List<DatVe> listItem = datVeService.getList();
        DefaultTableModel model = new ClassTableModel().setTableHoaDon(listItem, COLUMNS);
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

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    int selectedRowIndex = table.getSelectedRow();

                    selectedRowIndex = table.convertRowIndexToModel(selectedRowIndex);

                    int maDatVe = (int) model.getValueAt(selectedRowIndex, 0);
                    String maNv = model.getValueAt(selectedRowIndex, 1).toString().trim();
                    String maKh = model.getValueAt(selectedRowIndex, 2).toString();
                    String gio = model.getValueAt(selectedRowIndex, 4).toString();
                    String ngay = model.getValueAt(selectedRowIndex, 5).toString();
                    String tongTienStr = model.getValueAt(selectedRowIndex, 6).toString();
                    tongTienStr = tongTienStr.substring(0, tongTienStr.length() - 1);
                    double tongTien = Double.valueOf(tongTienStr);
                    new ChiTietHoaDonJDialog(null, true, maDatVe, maNv, maKh, gio, ngay, tongTien).setVisible(true);

                }
            }

        });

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

    public void setEven() {
        this.deleteBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                selectedRow = table.convertRowIndexToModel(selectedRow);
                if (selectedRow != -1) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    int maDatVe = Integer.valueOf(model.getValueAt(selectedRow, 0).toString().trim());
                    int result = JOptionPane.showConfirmDialog(jpnView, "Bạn có muốn xóa Đặt vé có mã " + maDatVe + "?", "Xóa", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        if (datVeService.delete(maDatVe)) {
                            JOptionPane.showMessageDialog(jpnView, "Đã xóa Đặt vé có mã " + maDatVe + " thành công!");
                            jpnView.removeAll();
                            setDataToTable();
                        } else {
                            JOptionPane.showMessageDialog(jpnView, "Xóa không thành công!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(jpnView, "Vui lòng chọn vào dòng bạn muốn xóa!");
                }
            }

        });
    }
}
