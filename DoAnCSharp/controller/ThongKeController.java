/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import bean.ThongKeDoanhThu;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.title.TextTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import service.ThongKeService;
import service.ThongKeServiceImpl;

/**
 *
 * @author Asus
 */
public class ThongKeController {

    private ThongKeService thongKeService = null;
    private JComboBox jcbYear;
    private JPanel jpnItem;

    public ThongKeController(JPanel jpnItem, JComboBox jcbYear) {
        this.jcbYear = jcbYear;
        thongKeService = new ThongKeServiceImpl();
        this.jpnItem = jpnItem;
        setCombo();
    }

    public void setCombo() {
        jcbYear.removeAll();
        List<Integer> listYear = thongKeService.getYear();
        for (int year : listYear) {
            jcbYear.addItem(year);
        }

        jcbYear.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                setDataToChart();
            }
        });
    }


    public void setDataToChart() {
        Integer selectedYear = (Integer) jcbYear.getSelectedItem();
        if (selectedYear == null) {
            return;
        }

        List<ThongKeDoanhThu> listItem = thongKeService.getList(selectedYear);
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        if (listItem != null && !listItem.isEmpty()) {
            for (ThongKeDoanhThu tk : listItem) {
                dataset.addValue(tk.getDoanhThu(), "Doanh Thu", "Tháng " + tk.getThang());
            }
        }

   
        JFreeChart barChart = ChartFactory.createBarChart(
                "Biểu đồ doanh thu năm " + selectedYear,
                "Tháng",
                "Doanh thu (VNĐ)",
                dataset,
                PlotOrientation.VERTICAL,
                false,
                true,
                false
        );

    
        barChart.setTitle(new TextTitle("Biểu đồ doanh thu năm " + selectedYear,
                new Font("Arial", Font.BOLD, 18)));

     
        CategoryPlot plot = barChart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.GRAY);

        BarRenderer renderer = new BarRenderer();
        Color[] colors = {new Color(79, 129, 189), new Color(192, 80, 77), new Color(155, 187, 89),
            new Color(128, 100, 162), new Color(255, 193, 7)};

        for (int i = 0; i < listItem.size(); i++) {
            renderer.setSeriesPaint(0, colors[i % colors.length]); // Lặp lại màu nếu số tháng nhiều hơn danh sách màu
        }

        renderer.setDrawBarOutline(false); 
        plot.setRenderer(renderer);

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(new Dimension(jpnItem.getWidth() - 1, jpnItem.getHeight() - 1));
        jpnItem.removeAll();
        jpnItem.setLayout(new CardLayout());
        jpnItem.add(chartPanel);
        jpnItem.validate();
        jpnItem.repaint();
    }
}
