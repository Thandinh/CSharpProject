using System;
using System.Collections.Generic;
using System.Drawing;
using System.Linq;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class ThongKeControl : UserControl
    {
        private DatVeService datVeService;
        private ChiTietDatVeService chiTietDatVeService;
        private PhimService phimService;
        private SuatChieuService suatChieuService;

        public ThongKeControl()
        {
            InitializeComponent();
            datVeService = new DatVeService();
            chiTietDatVeService = new ChiTietDatVeService();
            phimService = new PhimService();
            suatChieuService = new SuatChieuService();
        }

        private void ThongKeControl_Load(object sender, EventArgs e)
        {
            dtpFrom.Value = new DateTime(DateTime.Now.Year, DateTime.Now.Month, 1);
            dtpTo.Value = DateTime.Now;
            LoadStatistics();
        }

        private void btnThongKe_Click(object sender, EventArgs e)
        {
            LoadStatistics();
        }

        private void LoadStatistics()
        {
            try
            {
                DateTime fromDate = dtpFrom.Value.Date;
                DateTime toDate = dtpTo.Value.Date.AddDays(1).AddSeconds(-1);

                // Lấy dữ liệu
                List<DatVe> allDatVe = datVeService.GetAllDatVe()
                    .Where(dv => dv.NgayDat >= fromDate && dv.NgayDat <= toDate)
                    .ToList();

                List<ChiTietDatVe> allChiTiet = new List<ChiTietDatVe>();
                foreach (var dv in allDatVe)
                {
                    allChiTiet.AddRange(chiTietDatVeService.GetChiTietByMaDatVe(dv.MaDatVe));
                }

                // Thống kê tổng quan
                int tongSoVe = allChiTiet.Count;
                decimal tongDoanhThu = allDatVe.Sum(dv => dv.TongTien);
                int tongHoaDon = allDatVe.Count;
                decimal trungBinhHoaDon = tongHoaDon > 0 ? tongDoanhThu / tongHoaDon : 0;

                lblTongSoVe.Text = tongSoVe.ToString("N0");
                lblTongDoanhThu.Text = tongDoanhThu.ToString("N0") + " VNĐ";
                lblTongHoaDon.Text = tongHoaDon.ToString("N0");
                lblTrungBinh.Text = trungBinhHoaDon.ToString("N0") + " VNĐ";

                // Thống kê theo ngày
                var theoNgay = allDatVe
                    .GroupBy(dv => dv.NgayDat.Date)
                    .Select(g => new
                    {
                        Ngay = g.Key,
                        SoVe = g.Sum(dv => chiTietDatVeService.GetChiTietByMaDatVe(dv.MaDatVe).Count),
                        DoanhThu = g.Sum(dv => dv.TongTien)
                    })
                    .OrderBy(x => x.Ngay)
                    .ToList();

                dgvTheoNgay.DataSource = theoNgay;
                if (dgvTheoNgay.Columns.Count > 0)
                {
                    dgvTheoNgay.Columns["Ngay"].HeaderText = "Ngày";
                    dgvTheoNgay.Columns["Ngay"].DefaultCellStyle.Format = "dd/MM/yyyy";
                    dgvTheoNgay.Columns["SoVe"].HeaderText = "Số vé";
                    dgvTheoNgay.Columns["DoanhThu"].HeaderText = "Doanh thu";
                    dgvTheoNgay.Columns["DoanhThu"].DefaultCellStyle.Format = "N0";
                }

                // Thống kê theo phim
                var theoPhim = allDatVe
                    .GroupBy(dv => suatChieuService.GetSuatChieuById(dv.MaSuatChieu)?.MaPhim)
                    .Where(g => g.Key != null)
                    .Select(g =>
                    {
                        string maPhim = g.Key;
                        Phim phim = phimService.GetPhimById(maPhim);
                        int soVe = g.Sum(dv => chiTietDatVeService.GetChiTietByMaDatVe(dv.MaDatVe).Count);
                        decimal doanhThu = g.Sum(dv => dv.TongTien);
                        return new
                        {
                            TenPhim = phim?.TenPhim ?? "N/A",
                            SoVe = soVe,
                            DoanhThu = doanhThu
                        };
                    })
                    .OrderByDescending(x => x.DoanhThu)
                    .ToList();

                dgvTheoPhim.DataSource = theoPhim;
                if (dgvTheoPhim.Columns.Count > 0)
                {
                    dgvTheoPhim.Columns["TenPhim"].HeaderText = "Tên phim";
                    dgvTheoPhim.Columns["SoVe"].HeaderText = "Số vé";
                    dgvTheoPhim.Columns["DoanhThu"].HeaderText = "Doanh thu";
                    dgvTheoPhim.Columns["DoanhThu"].DefaultCellStyle.Format = "N0";
                }

                // Vẽ biểu đồ đơn giản
                DrawSimpleChart(theoNgay);
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi thống kê: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void DrawSimpleChart(dynamic data)
        {
            try
            {
                if (panelChart.Width == 0 || panelChart.Height == 0) return;

                Bitmap bmp = new Bitmap(panelChart.Width, panelChart.Height);
                using (Graphics g = Graphics.FromImage(bmp))
                {
                    g.Clear(Color.White);

                    var dataList = ((IEnumerable<dynamic>)data).ToList();
                    if (dataList.Count == 0) return;

                    // Tìm giá trị max
                    decimal maxDoanhThu = dataList.Max(x => (decimal)x.DoanhThu);
                    if (maxDoanhThu == 0) return;

                    // Vẽ các cột
                    int margin = 40;
                    int chartWidth = panelChart.Width - 2 * margin;
                    int chartHeight = panelChart.Height - 2 * margin;
                    int barWidth = Math.Max(10, chartWidth / dataList.Count - 10);

                    for (int i = 0; i < dataList.Count; i++)
                    {
                        decimal doanhThu = (decimal)dataList[i].DoanhThu;
                        int barHeight = (int)(doanhThu / maxDoanhThu * chartHeight);

                        int x = margin + i * (barWidth + 10);
                        int y = panelChart.Height - margin - barHeight;

                        // Vẽ cột
                        g.FillRectangle(Brushes.CornflowerBlue, x, y, barWidth, barHeight);
                        g.DrawRectangle(Pens.DarkBlue, x, y, barWidth, barHeight);

                        // Vẽ nhãn ngày
                        DateTime ngay = (DateTime)dataList[i].Ngay;
                        string label = ngay.ToString("dd/MM");
                        SizeF labelSize = g.MeasureString(label, new Font("Segoe UI", 7));
                        g.DrawString(label, new Font("Segoe UI", 7), Brushes.Black,
                            x + barWidth / 2 - labelSize.Width / 2, panelChart.Height - margin + 5);
                    }

                    // Vẽ trục
                    g.DrawLine(Pens.Black, margin, panelChart.Height - margin, 
                        panelChart.Width - margin, panelChart.Height - margin);
                    g.DrawLine(Pens.Black, margin, margin, margin, panelChart.Height - margin);

                    // Vẽ grid ngang
                    for (int i = 0; i <= 5; i++)
                    {
                        int y = panelChart.Height - margin - (chartHeight * i / 5);
                        g.DrawLine(Pens.LightGray, margin, y, panelChart.Width - margin, y);
                        
                        decimal value = maxDoanhThu * i / 5;
                        g.DrawString(value.ToString("N0"), new Font("Segoe UI", 7), Brushes.Black, 5, y - 7);
                    }
                }

                if (panelChart.BackgroundImage != null)
                    panelChart.BackgroundImage.Dispose();
                
                panelChart.BackgroundImage = bmp;
                panelChart.BackgroundImageLayout = ImageLayout.Stretch;
            }
            catch (Exception ex)
            {
                // Không hiển thị lỗi vẽ biểu đồ
                System.Diagnostics.Debug.WriteLine("Chart error: " + ex.Message);
            }
        }

        private void btnExport_Click(object sender, EventArgs e)
        {
            try
            {
                SaveFileDialog saveDialog = new SaveFileDialog
                {
                    Filter = "CSV files (*.csv)|*.csv|All files (*.*)|*.*",
                    FileName = $"ThongKe_{DateTime.Now:yyyyMMdd}.csv"
                };

                if (saveDialog.ShowDialog() == DialogResult.OK)
                {
                    using (System.IO.StreamWriter writer = new System.IO.StreamWriter(saveDialog.FileName, false, System.Text.Encoding.UTF8))
                    {
                        writer.WriteLine($"THỐNG KÊ DOANH THU");
                        writer.WriteLine($"Từ ngày,{dtpFrom.Value:dd/MM/yyyy}");
                        writer.WriteLine($"Đến ngày,{dtpTo.Value:dd/MM/yyyy}");
                        writer.WriteLine();
                        writer.WriteLine($"Tổng số vé,{lblTongSoVe.Text}");
                        writer.WriteLine($"Tổng doanh thu,{lblTongDoanhThu.Text}");
                        writer.WriteLine($"Tổng hóa đơn,{lblTongHoaDon.Text}");
                        writer.WriteLine($"Trung bình/hóa đơn,{lblTrungBinh.Text}");
                    }

                    MessageBox.Show("Xuất báo cáo thành công!", "Thông báo", 
                        MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi xuất báo cáo: " + ex.Message, "Lỗi", 
                    MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}
