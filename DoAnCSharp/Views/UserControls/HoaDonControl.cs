using System;
using System.Collections.Generic;
using System.Linq;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class HoaDonControl : UserControl
    {
        private DatVeService datVeService;
        private ChiTietDatVeService chiTietDatVeService;
        private KhachHangService khachHangService;
        private int? selectedMaDatVe = null;

        public HoaDonControl()
        {
            InitializeComponent();
            datVeService = new DatVeService();
            chiTietDatVeService = new ChiTietDatVeService();
            khachHangService = new KhachHangService();
        }

        private void HoaDonControl_Load(object sender, EventArgs e)
        {
            LoadData();
            dtpFrom.Value = DateTime.Now.AddMonths(-1);
            dtpTo.Value = DateTime.Now;
        }

        private void LoadData()
        {
            try
            {
                List<DatVe> list = datVeService.GetAllDatVe();
                
                // Lọc theo ngày nếu cần
                if (chkFilterDate.Checked)
                {
                    list = list.Where(dv => dv.NgayDat.Date >= dtpFrom.Value.Date && 
                                            dv.NgayDat.Date <= dtpTo.Value.Date).ToList();
                }

                dataGridView.DataSource = list;

                if (dataGridView.Columns.Count > 0)
                {
                    dataGridView.Columns["MaDatVe"].HeaderText = "Mã đặt vé";
                    dataGridView.Columns["MaKH"].HeaderText = "Mã KH";
                    dataGridView.Columns["NgayDat"].HeaderText = "Ngày đặt";
                    dataGridView.Columns["TongTien"].HeaderText = "Tổng tiền";
                    
                    dataGridView.Columns["TongTien"].DefaultCellStyle.Format = "N0";
                }

                // Tính tổng doanh thu
                decimal tongDoanhThu = list.Sum(dv => dv.TongTien);
                lblTongDoanhThu.Text = $"Tổng doanh thu: {tongDoanhThu:N0} VNĐ";
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải dữ liệu: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnSearch_Click(object sender, EventArgs e)
        {
            LoadData();
        }

        private void btnRefresh_Click(object sender, EventArgs e)
        {
            chkFilterDate.Checked = false;
            txtSearch.Clear();
            LoadData();
        }

        private void btnViewDetail_Click(object sender, EventArgs e)
        {
            if (selectedMaDatVe == null)
            {
                MessageBox.Show("Vui lòng chọn hóa đơn để xem chi tiết!", "Thông báo", 
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            try
            {
                DatVe datVe = datVeService.GetDatVeById(selectedMaDatVe.Value);
                List<ChiTietDatVe> chiTietList = chiTietDatVeService.GetChiTietByMaDatVe(selectedMaDatVe.Value);
                KhachHang khachHang = khachHangService.GetKhachHangById(datVe.MaKH);

                string message = $"=== CHI TIẾT HÓA ĐƠN ===\n\n";
                message += $"Mã hóa đơn: {datVe.MaDatVe}\n";
                message += $"Khách hàng: {khachHang?.HoTen ?? "N/A"}\n";
                message += $"Số điện thoại: {khachHang?.SoDT ?? "N/A"}\n";
                message += $"Ngày đặt: {datVe.NgayDat:dd/MM/yyyy HH:mm}\n\n";
                message += $"Chi tiết vé:\n";
                message += $"{"STT",-5} {"Mã ghế",-10} {"Giá vé",15}\n";
                message += new string('-', 40) + "\n";

                int stt = 1;
                foreach (var ct in chiTietList)
                {
                    message += $"{stt,-5} {ct.MaGhe,-10} {ct.GiaVe,15:N0}\n";
                    stt++;
                }

                message += new string('-', 40) + "\n";
                message += $"{"Tổng cộng:",20} {datVe.TongTien,15:N0} VNĐ\n";

                MessageBox.Show(message, "Chi tiết hóa đơn", MessageBoxButtons.OK, MessageBoxIcon.Information);
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (selectedMaDatVe == null)
            {
                MessageBox.Show("Vui lòng chọn hóa đơn cần xóa!", "Thông báo", 
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            DialogResult result = MessageBox.Show($"Bạn có chắc muốn xóa hóa đơn '{selectedMaDatVe}'?",
                "Xác nhận xóa", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                try
                {
                    // Xóa chi tiết trước
                    List<ChiTietDatVe> chiTietList = chiTietDatVeService.GetChiTietByMaDatVe(selectedMaDatVe.Value);
                    foreach (var ct in chiTietList)
                    {
                        chiTietDatVeService.DeleteChiTietDatVe(ct.MaChiTiet);
                    }

                    // Xóa đặt vé
                    if (datVeService.DeleteDatVe(selectedMaDatVe.Value))
                    {
                        MessageBox.Show("Xóa hóa đơn thành công!", "Thông báo", 
                            MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        selectedMaDatVe = null;
                    }
                    else
                    {
                        MessageBox.Show("Xóa hóa đơn thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                catch (Exception ex)
                {
                    MessageBox.Show("Lỗi: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
            }
        }

        private void dataGridView_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dataGridView.Rows[e.RowIndex];
                selectedMaDatVe = Convert.ToInt32(row.Cells["MaDatVe"].Value);
            }
        }

        private void txtSearch_TextChanged(object sender, EventArgs e)
        {
            if (string.IsNullOrWhiteSpace(txtSearch.Text))
            {
                LoadData();
                return;
            }

            try
            {
                string keyword = txtSearch.Text.ToLower();
                List<DatVe> allList = datVeService.GetAllDatVe();
                List<DatVe> filteredList = allList.Where(dv => 
                    dv.MaDatVe.ToString().Contains(keyword) ||
                    dv.MaKH.ToLower().Contains(keyword)).ToList();

                dataGridView.DataSource = filteredList;

                decimal tongDoanhThu = filteredList.Sum(dv => dv.TongTien);
                lblTongDoanhThu.Text = $"Tổng doanh thu: {tongDoanhThu:N0} VNĐ";
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tìm kiếm: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
    }
}
