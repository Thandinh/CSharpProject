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
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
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
import model.NhanVien;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import service.NhanVienService;
import service.NhanVienServiceImpl;
import utility.ClassTableModel;
import view.ThongTinNhanVienJDialog;

/**
 *
 * @author Asus
 */
public class QuanLyNhanVienController {

    private JPanel jpnView;
    private JButton btnAdd;
    private JTextField jtfSearch;
    private JButton btnDelete;
    private JButton btnExcel;

    private NhanVienService nhanVienService = null;

    private final String[] COLUMNS = {"Mã NV", "TÊN NHÂN VIÊN", "GIỚI TÍNH", "CHỨC VỤ", "NGÀY SINH", "SỐ ĐIỆN THOẠI", "ĐỊA CHỈ", "TÊN TÀI KHOẢN", "MẬT KHẨU", "TÌNH TRẠNG"};

    private JTable table = null;
    private TableRowSorter<TableModel> rowSorter = null;

    public QuanLyNhanVienController(JPanel jpnView, JButton btnAdd, JTextField jtfSearch, JButton btnDelete, JButton btnExcel) {
        this.jpnView = jpnView;
        this.btnAdd = btnAdd;
        this.jtfSearch = jtfSearch;
        this.btnDelete = btnDelete;
        this.btnExcel = btnExcel;
        this.nhanVienService = new NhanVienServiceImpl();
    }

    public void setDataToTable() {
        List<NhanVien> listItem = nhanVienService.getList();
        DefaultTableModel model = new ClassTableModel().setTableNhanVien(listItem, COLUMNS);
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

                    NhanVien nv = new NhanVien();
                    nv.setMaNhanVien(model.getValueAt(selectedRowIndex, 0).toString());
                    nv.setHoTen(model.getValueAt(selectedRowIndex, 1).toString());
                    nv.setGioiTinh(model.getValueAt(selectedRowIndex, 2).toString().equalsIgnoreCase("Nam") ? true : false);
                    nv.setChucVu(model.getValueAt(selectedRowIndex, 3).toString());
                    nv.setNgaySinh((Date) model.getValueAt(selectedRowIndex, 4));
                    nv.setSdt(model.getValueAt(selectedRowIndex, 5) != null ? model.getValueAt(selectedRowIndex, 5).toString() : "");
                    nv.setDiaChi(model.getValueAt(selectedRowIndex, 6) != null ? model.getValueAt(selectedRowIndex, 6).toString() : "");
                    nv.setTenTaiKhoan(model.getValueAt(selectedRowIndex, 7) != null ? model.getValueAt(selectedRowIndex, 7).toString() : "");
                    nv.setMatKhau(model.getValueAt(selectedRowIndex, 8) != null ? model.getValueAt(selectedRowIndex, 8).toString() : "");
                    nv.setTinhTrang((Boolean) model.getValueAt(selectedRowIndex, 9));

                    new ThongTinNhanVienJDialog(null, true, nv).setVisible(true);
                }
            }
        });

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
        btnAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new ThongTinNhanVienJDialog(null, true, new NhanVien()).setVisible(true);
            }
        });

        btnDelete.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                selectedRow = table.convertRowIndexToModel(selectedRow);
                if (selectedRow != -1) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    String maNhanVien = model.getValueAt(selectedRow, 0).toString();
                    int result = JOptionPane.showConfirmDialog(jpnView, "Bạn có muốn xóa nhân viên có mã " + maNhanVien + "?", "Xóa", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        if (nhanVienService.delete(maNhanVien)) {
                            JOptionPane.showMessageDialog(jpnView, "Đã xóa nhân viên có mã " + maNhanVien + " thành công!");
                            jpnView.removeAll();
                            setDataToTable();
                        } else {
                            JOptionPane.showMessageDialog(jpnView, "Xóa không thành công!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(jpnView, "Vui lòng chọn vào nhân viên bạn muốn xóa!");
                }
            }
        });

        this.btnExcel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try (XSSFWorkbook workbook = new XSSFWorkbook()) {
                    XSSFSheet sheet = workbook.createSheet("Nhân viên");
                    int[] columnWidths = {2000, 4000, 8000, 4000, 4000, 7000, 7000, 7000, 6000, 6000};
                    for (int i = 0; i < columnWidths.length; i++) {
                        sheet.setColumnWidth(i, columnWidths[i]);
                    }

                    XSSFRow row;
                    Cell cell;

                    row = sheet.createRow(0);
                    row.setHeight((short) 600);
                    cell = row.createCell(5, CellType.STRING);
                    cell.setCellValue("DANH SÁCH NHÂN VIÊN");

                    XSSFCellStyle titleStyle = workbook.createCellStyle();
                    XSSFFont titleFont = workbook.createFont();
                    titleFont.setFontHeightInPoints((short) 16);
                    titleFont.setBold(true);
                    titleStyle.setFont(titleFont);
                    titleStyle.setAlignment(HorizontalAlignment.CENTER);
                    cell.setCellStyle(titleStyle);

                    String[] headers = {"STT", "Mã NV", "Họ và tên", "Giới tính", "Chức vụ", "Ngày sinh", "Số điện thoại", "Địa chỉ", "Tài Khoản", "Mật khẩu"};
                    row = sheet.createRow(1);
                    row.setHeight((short) 500);

                    XSSFCellStyle headerStyle = workbook.createCellStyle();
                    XSSFFont headerFont = workbook.createFont();
                    headerFont.setFontHeightInPoints((short) 12);
                    headerFont.setBold(true);
                    headerStyle.setFont(headerFont);
                    headerStyle.setAlignment(HorizontalAlignment.CENTER);
                    
                    

                    for (int i = 0; i < headers.length; i++) {
                        cell = row.createCell(i, CellType.STRING);
                        cell.setCellValue(headers[i]);
                        cell.setCellStyle(headerStyle);
                    }

                    List<NhanVien> list = nhanVienService.getList();

                    for (int i = 0; i < list.size(); i++) {
                        NhanVien nv = list.get(i);

                        row = sheet.createRow(2 + i);
                        row.setHeight((short) 400);

                        row.createCell(0).setCellValue(i + 1);
                        row.createCell(1).setCellValue(nv.getMaNhanVien());
                        row.createCell(2).setCellValue(nv.getHoTen());
                        row.createCell(3).setCellValue(nv.isGioiTinh() ? "Nam" : "Nữ");
                        row.createCell(4).setCellValue(nv.getChucVu());
                        row.createCell(5).setCellValue(new SimpleDateFormat("dd/MM/yyyy").format(nv.getNgaySinh()));
                        row.createCell(6).setCellValue(nv.getSdt());
                        row.createCell(7).setCellValue(nv.getDiaChi());
                        row.createCell(8).setCellValue(nv.getTenTaiKhoan());
                        row.createCell(9).setCellValue(nv.getMatKhau());
                    }

                    JFileChooser fcChooser = new JFileChooser();
                    int result = fcChooser.showSaveDialog(null);
                    if (result == JFileChooser.APPROVE_OPTION) {
                        File file = fcChooser.getSelectedFile();
                        try (FileOutputStream fos = new FileOutputStream(file)) {
                            workbook.write(fos);
                            JOptionPane.showMessageDialog(null, "Xuất Excel thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Đã xảy ra lỗi khi xuất file Excel.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

    }

}
