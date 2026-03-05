/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
import model.Phim;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import service.PhimService;
import service.PhimServiceImpl;
import utility.ClassTableModel;
import view.ThongTinPhimJDialog;

/**
 *
 * @author Asus
 */
public class QuanLyPhimController {

    private JPanel jpnView;
    private JTextField jtfSearch;
    private JComboBox cbTheLoai;
    private JComboBox cbQuocGia;
    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnExcel;

    private PhimService phimService = null;

    private final String[] COLUMNS = {"MÃ PHIM", "TÊN PHIM", "THỂ LOẠI", "ĐẠO DIỄN", "QUỐC GIA", "NĂM PHÁT HÀNH", "MÔ TẢ", "THỜI LƯỢNG"};

    private JTable table = null;
    private TableRowSorter<TableModel> rowSorter = null;

    List<Phim> listItem = null;

    public QuanLyPhimController(JPanel jpnView, JTextField jtfSearch, JComboBox cbTheLoai, JComboBox cbQuocGia, JButton btnAdd, JButton btnDelete, JButton btnExcel) {
        this.jpnView = jpnView;
        this.jtfSearch = jtfSearch;
        this.cbTheLoai = cbTheLoai;
        this.cbQuocGia = cbQuocGia;
        this.btnAdd = btnAdd;
        this.btnDelete = btnDelete;
        this.btnExcel = btnExcel;

        phimService = new PhimServiceImpl();
        listItem = phimService.getList();
    }

    public void setDataToTable() {

        DefaultTableModel model = new ClassTableModel().setTablePhim(listItem, COLUMNS);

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

                    Phim p = new Phim();

//                    {"MÃ PHIM", "TÊN PHIM", "THỂ LOẠI", "ĐẠO DIỄN", "QUỐC GIA", "NĂM PHÁT HÀNH", "MÔ TẢ", "THỜI LƯỢNG"};
                    p.setMaPhim(model.getValueAt(selectedRowIndex, 0).toString());
                    p.setTenPhim(model.getValueAt(selectedRowIndex, 1).toString());
                    p.setTheLoai(model.getValueAt(selectedRowIndex, 2) != null ? model.getValueAt(selectedRowIndex, 2).toString() : "");
                    p.setDaoDien(model.getValueAt(selectedRowIndex, 3) != null ? model.getValueAt(selectedRowIndex, 3).toString() : "");
                    p.setQuocGia(model.getValueAt(selectedRowIndex, 4) != null ? model.getValueAt(selectedRowIndex, 4).toString() : "");
                    p.setNamPhatHanh(Integer.valueOf(model.getValueAt(selectedRowIndex, 5).toString()));
                    p.setMoTa(model.getValueAt(selectedRowIndex, 6) != null ? model.getValueAt(selectedRowIndex, 6).toString() : "");
                    p.setThoiLuong(Integer.valueOf(model.getValueAt(selectedRowIndex, 7).toString()));

                    new ThongTinPhimJDialog(null, true, p).setVisible(true);
                }
            }

        });

        table.getColumnModel().getColumn(6).setMaxWidth(0);
        table.getColumnModel().getColumn(6).setMinWidth(0);
        table.getColumnModel().getColumn(6).setPreferredWidth(0);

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

        jpnView.getParent().validate();
        jpnView.getParent().repaint();
    }

    public void setEvent() {
        btnAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new ThongTinPhimJDialog(null, true, new Phim()).setVisible(true);
            }

        });

        btnDelete.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (table.getSelectedRow() >= 0) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    String maPhim = model.getValueAt(table.getSelectedRow(), 0).toString();
                    int result = JOptionPane.showConfirmDialog(jpnView, "Bạn có muốn xóa phim có mã " + maPhim + "?", "Xóa", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        if (phimService.deleteByMaPhim(maPhim)) {
                            JOptionPane.showMessageDialog(jpnView, "Đã xóa phim có mã " + maPhim + " thành công!");
                            jpnView.removeAll();
                            setDataToTable();
                        } else {
                            JOptionPane.showMessageDialog(jpnView, "Xóa không thành công");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(jpnView, "Vui lòng chọn vào phim bạn muốn xóa");
                }
            }

        });

        cbQuocGia.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                locDuLieuTheoTheLoaiQuocGia();
            }
        });

        cbTheLoai.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                locDuLieuTheoTheLoaiQuocGia();
            }
        });

        this.btnExcel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
//                   private final String[] COLUMNS = {"MÃ PHIM", "TÊN PHIM", "THỂ LOẠI", "ĐẠO DIỄN", "QUỐC GIA", "NĂM PHÁT HÀNH", "MÔ TẢ", "THỜI LƯỢNG"};
                try (XSSFWorkbook workbook = new XSSFWorkbook()) {
                    XSSFSheet sheet = workbook.createSheet("Phim");
                    int[] columnWidths = {2000, 3000, 8000, 4000, 7000, 4000, 5000, 3000};
                    for (int i = 0; i < columnWidths.length; i++) {
                        sheet.setColumnWidth(i, columnWidths[i]);
                    }

                    XSSFRow row;
                    Cell cell;

                    row = sheet.createRow(0);
                    row.setHeight((short) 600);
                    cell = row.createCell(5, CellType.STRING);
                    cell.setCellValue("DANH SÁCH PHIM");

                    XSSFCellStyle titleStyle = workbook.createCellStyle();
                    XSSFFont titleFont = workbook.createFont();
                    titleFont.setFontHeightInPoints((short) 16);
                    titleFont.setBold(true);
                    titleStyle.setFont(titleFont);
                    titleStyle.setAlignment(HorizontalAlignment.CENTER);
                    cell.setCellStyle(titleStyle);

                    String[] headers = {"STT", "Mã phim", "Tên phim", "Thể loại", "Đạo diễn", "Quốc gia", "Năm phát hành", "Thời lượng"};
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

                    List<Phim> listPhim = phimService.getList();

                    for (int i = 0; i < listPhim.size(); i++) {
                        Phim p = listPhim.get(i);

                        row = sheet.createRow(2 + i);
                        row.setHeight((short) 400);

                        row.createCell(0).setCellValue(i + 1);
                        row.createCell(1).setCellValue(p.getMaPhim());
                        row.createCell(2).setCellValue(p.getTenPhim());
                        row.createCell(3).setCellValue(p.getTheLoai());
                        row.createCell(4).setCellValue(p.getDaoDien());
                        row.createCell(5).setCellValue(p.getQuocGia());
                        row.createCell(6).setCellValue(p.getNamPhatHanh());
                        row.createCell(7).setCellValue(p.getThoiLuong());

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

    public void locDuLieuTheoTheLoaiQuocGia() {
        String theLoai;
        String quocGia;
        //Hành động
        //Tình cảm
        //Hoạt hình
        //Hài
        //Kinh dị
        //Hình sự
        //Chiến tranh
        //Khoa học viễn tưởng
        if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Hành động")) {
            theLoai = "Hành động";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Tình cảm")) {
            theLoai = "Tình cảm";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Hoạt hình")) {
            theLoai = "Hoạt hình";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Hài")) {
            theLoai = "Hài";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Kinh dị")) {
            theLoai = "Kinh dị";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Hình sự")) {
            theLoai = "Hình sự";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Chiến tranh")) {
            theLoai = "Chiến tranh";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Khoa học viễn tưởng")) {
            theLoai = "Khoa học viễn tưởng";
        } else if (cbTheLoai.getSelectedItem().toString().equalsIgnoreCase("Phim tài liệu")) {
            theLoai = "Phim tài liệu";
        } else {
            theLoai = "";
        }

        //        
        //Quốc gia
        //Việt Nam
        //Hàn Quốc
        //Thái Lan
        //Mỹ
        //Ấn Độ
        //Trung Quốc
        //Châu Âu
        if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Việt Nam")) {
            quocGia = "Việt Nam";
        } else if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Hàn Quốc")) {
            quocGia = "Hàn Quốc";
        } else if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Thái Lan")) {
            quocGia = "Thái Lan";
        } else if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Mỹ")) {
            quocGia = "Mỹ";
        } else if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Ấn Độ")) {
            quocGia = "Ấn Độ";
        } else if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Trung Quốc")) {
            quocGia = "Trung Quốc";
        } else if (cbQuocGia.getSelectedItem().toString().equalsIgnoreCase("Châu Âu")) {
            quocGia = "Châu Âu";
        } else {
            quocGia = "";
        }
        this.listItem = phimService.locDuLieuTheLoaiQuocGia(theLoai, quocGia);
        this.jpnView.removeAll();
        this.setDataToTable();
    }
}
