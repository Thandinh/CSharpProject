/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import bean.Ghe;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.color.Color;

import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JFileChooser;
import model.NhanVien;
import model.SuatChieuChiTiet;

/**
 *
 * @author Asus
 */
public class TaoHoaDonPDF {

    String maHoaDon = "";
    SuatChieuChiTiet scct = null;
    String tenKh = "";
    String diaChiKh = "";
    String sdtKh = "";
    NhanVien nhanVien = null;
    List<Ghe> listGhe = null;

    public TaoHoaDonPDF(String maHoaDon, SuatChieuChiTiet scct, String tenKh, String dcKh, String sdtKh, NhanVien nv, List<Ghe> listGhe) {
        this.maHoaDon = maHoaDon;
        this.scct = scct;
        this.tenKh = tenKh;
        this.diaChiKh = dcKh;
        this.sdtKh = sdtKh;
        this.nhanVien = nv;
        this.listGhe = listGhe;
    }

    public boolean createPDF() throws MalformedURLException {
        PdfWriter pdfWriter = null;
        try {

            JFileChooser fcChooser = new JFileChooser();
            int result = fcChooser.showSaveDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fcChooser.getSelectedFile();
                pdfWriter = new PdfWriter(file);
                PdfDocument pdfDocument = new PdfDocument(pdfWriter);

                pdfDocument.setDefaultPageSize(PageSize.A4);

                Document document = new Document(pdfDocument);

                String imagePath = getClass().getClassLoader().getResource("images/cinema2.png").getPath();
                ImageData imageData = ImageDataFactory.create(imagePath);

                Image image = new Image(imageData);

                float x = pdfDocument.getDefaultPageSize().getWidth() / 2;
                float y = pdfDocument.getDefaultPageSize().getHeight() / 2;
                image.setFixedPosition(x - 150, y - 170);
                image.setOpacity(0.1f);
                document.add(image);

                float threecol = 190f;
                float twocol = 285f;
                float twocol150 = twocol + 150f;
                float twocolumnWidth[] = {twocol150, twocol};
                float threeColumnWidth[] = {threecol, threecol, threecol};
                float fullwidth[] = {threecol * 3};
                Paragraph onesp = new Paragraph("\n");

                Table table = new Table(twocolumnWidth);
                table.addCell(new Cell().add("MyCinema").setFontSize(20f).setBorder(Border.NO_BORDER).setBold());

                Table nestedtable = new Table(new float[]{twocol / 2, twocol / 2});
                nestedtable.addCell(getHeaderTextCell("No."));
                nestedtable.addCell(getHeaderCellValue(maHoaDon));
                nestedtable.addCell(getHeaderTextCell("Date"));
                LocalDate today = LocalDate.now();
                String date = today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                nestedtable.addCell(getHeaderCellValue(date));

                table.addCell(new Cell().add(nestedtable).setBorder(Border.NO_BORDER));

                Border gb = new SolidBorder(Color.GRAY, 2f);
                Table divider = new Table(fullwidth);
                divider.setBorder(gb);

                document.add(table);
                document.add(onesp);
                document.add(divider);
                document.add(onesp);

                Table twoColTable = new Table(twocolumnWidth);
                twoColTable.addCell(getBillingandShippingCell("Thong tin"));
                twoColTable.addCell(getBillingandShippingCell("Khach hang"));
                document.add(twoColTable.setMarginBottom(12f));

                Table twoColTable2 = new Table(twocolumnWidth);
                twoColTable2.addCell(getCell10fLeft("Ten Phim", Boolean.TRUE));
                twoColTable2.addCell(getCell10fLeft("Ten", Boolean.TRUE));
                twoColTable2.addCell(getCell10fLeft(chuyenVeChuKhongDau(scct.getTenPhim()), Boolean.FALSE));
                twoColTable2.addCell(getCell10fLeft(chuyenVeChuKhongDau(tenKh), Boolean.FALSE));
                document.add(twoColTable2);

                Table twoColTable3 = new Table(twocolumnWidth);
                twoColTable3.addCell(getCell10fLeft("Dao dien", Boolean.TRUE));
                twoColTable3.addCell(getCell10fLeft("Dia chi", Boolean.TRUE));
                twoColTable3.addCell(getCell10fLeft(chuyenVeChuKhongDau(scct.getDaoDien()), Boolean.FALSE));
                twoColTable3.addCell(getCell10fLeft(chuyenVeChuKhongDau(diaChiKh), Boolean.FALSE));
                document.add(twoColTable3);

                Table twoColTable4 = new Table(twocolumnWidth);
                twoColTable4.addCell(getCell10fLeft("Thoi Luong", Boolean.TRUE));
                twoColTable4.addCell(getCell10fLeft("SDT", Boolean.TRUE));
                twoColTable4.addCell(getCell10fLeft(chuyenVeChuKhongDau(scct.getThoiLuong() + " Phút"), Boolean.FALSE));
                twoColTable4.addCell(getCell10fLeft(chuyenVeChuKhongDau(sdtKh), Boolean.FALSE));
                document.add(twoColTable4);

                float oneColumnWidth[] = {twocol150};

                Table oneColTable1 = new Table(oneColumnWidth);

                oneColTable1.addCell(getCell10fLeft("Thoi gian chieu", Boolean.TRUE));
                oneColTable1.addCell(getCell10fLeft(scct.getGioBatDau().toString() + " " + scct.getNgayChieu().toString(), Boolean.FALSE));
                document.add(oneColTable1.setMarginBottom(10f));

                Table tableDivider2 = new Table(fullwidth);
                Border dgb = new DashedBorder(Color.GRAY, 0.5f);
                document.add(tableDivider2.setBorder(dgb));
                Paragraph producPara = new Paragraph(chuyenVeChuKhongDau(scct.getTenPhong()));
                document.add(producPara.setBold());

                Table threeColTable1 = new Table(threeColumnWidth);
                threeColTable1.setBackgroundColor(Color.BLACK, 0.7f);
                threeColTable1.addCell(new Cell().add("STT").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER));
                threeColTable1.addCell(new Cell().add("GHE").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
                threeColTable1.addCell(new Cell().add("GIA").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setMarginRight(15f).setTextAlignment(TextAlignment.RIGHT));
                document.add(threeColTable1);

                Table threeColTable2 = new Table(threeColumnWidth);

                int totalSum = 0;

                for (int i = 0; i < listGhe.size(); i++) {
                    Ghe g = listGhe.get(i);
                    String stt = String.valueOf((i + 1));
                    String tenGhe = g.getText();
                    String gia = String.valueOf(g.getGia());
                    threeColTable2.addCell(new Cell().add(stt).setBorder(Border.NO_BORDER).setMarginLeft(10f));
                    threeColTable2.addCell(new Cell().add(tenGhe).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
                    threeColTable2.addCell(new Cell().add(gia).setBorder(Border.NO_BORDER).setMargin(15f).setTextAlignment(TextAlignment.RIGHT));
                    totalSum += g.getGia();
                }

                document.add(threeColTable2.setMarginBottom(20f));

                float onetwo[] = {threecol + 125f, threecol * 2};
                Table threeColTable4 = new Table(onetwo);
                threeColTable4.addCell(new Cell().add("").setBorder(Border.NO_BORDER));
                threeColTable4.addCell(new Cell().add(tableDivider2).setBorder(Border.NO_BORDER));
                document.add(threeColTable4);

                Table threeColTable3 = new Table(threeColumnWidth);
                threeColTable3.addCell(new Cell().add("").setBorder(Border.NO_BORDER));
                threeColTable3.addCell(new Cell().add("Tong tien").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
                threeColTable3.addCell(new Cell().add(String.valueOf(totalSum + " VND")).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));

                document.add(threeColTable3);
                document.add(tableDivider2);

                document.add(new Paragraph("Nhan vien xuat ve: " + chuyenVeChuKhongDau(nhanVien.getHoTen())));

                document.add(new Paragraph("\n"));
                document.add(divider.setBorder(new SolidBorder(Color.GRAY, 1)).setMarginBottom(15f));

                Table tb = new Table(fullwidth);
                tb.addCell(new Cell().add("CHUC BAN XEM PHIM VUI VE :D\n").setBold().setBorder(Border.NO_BORDER));

                document.add(tb);

                document.close();
                System.out.println("Create PDF Success!");
                return true;
            }

        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            return false;
        } finally {
            try {
                pdfWriter.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        return false;
    }

    public static Cell getHeaderTextCell(String textValue) {
        return new Cell().add(textValue).setBold().setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT);
    }

    public static Cell getHeaderCellValue(String textValue) {
        return new Cell().add(textValue).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
    }

    public static Cell getBillingandShippingCell(String textValue) {
        return new Cell().add(textValue).setFontSize(12f).setBold().setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
    }

    public static Cell getCell10fLeft(String textValue, Boolean isBold) {
        Cell myCell = new Cell().add(textValue).setFontSize(10f).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
        return isBold ? myCell.setBold() : myCell;
    }

    public String chuyenVeChuKhongDau(String text) {
        if (text == null) {
            return null;
        }

        // Chuyển đổi các ký tự đặc biệt không thuộc nhóm ký tự tổ hợp
        text = text.replace("đ", "d").replace("Đ", "D");

        // Chuẩn hóa Unicode
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);

        // Loại bỏ tất cả dấu thanh (sắc, huyền, hỏi, ngã, nặng)
        Pattern pattern = Pattern.compile("\\p{M}");
        return pattern.matcher(normalized).replaceAll("");
    }

}
