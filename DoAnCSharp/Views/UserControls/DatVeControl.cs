using System;
using System.Collections.Generic;
using System.Drawing;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class DatVeControl : UserControl
    {
        private SuatChieuService suatChieuService;

        public DatVeControl()
        {
            InitializeComponent();
            suatChieuService = new SuatChieuService();
        }

        private void DatVeControl_Load(object sender, EventArgs e)
        {
            LoadData();
        }

        private void LoadData()
        {
            try
            {
                List<SuatChieuChiTiet> list = suatChieuService.GetAllSuatChieuChiTiet();

                if (list == null || list.Count == 0)
                {
                    MessageBox.Show("Chưa có suất chiếu nào!\nVui lòng liên hệ quản lý để thêm suất chiếu.", 
                        "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }

                dataGridView.DataSource = list;

                if (dataGridView.Columns.Count > 0)
                {
                    dataGridView.Columns["MaSuatChieu"].HeaderText = "Mã";
                    dataGridView.Columns["MaSuatChieu"].Width = 60;
                    dataGridView.Columns["NgayChieu"].HeaderText = "Ngày chiếu";
                    dataGridView.Columns["NgayChieu"].Width = 100;
                    dataGridView.Columns["GioBatDau"].HeaderText = "Giờ chiếu";
                    dataGridView.Columns["GioBatDau"].Width = 80;
                    dataGridView.Columns["TenPhim"].HeaderText = "Tên phim";
                    dataGridView.Columns["TenPhim"].Width = 250;
                    dataGridView.Columns["DaoDien"].HeaderText = "Đạo diễn";
                    dataGridView.Columns["DaoDien"].Width = 150;
                    dataGridView.Columns["ThoiLuong"].HeaderText = "Phút";
                    dataGridView.Columns["ThoiLuong"].Width = 60;
                    dataGridView.Columns["TenPhong"].HeaderText = "Phòng";
                    dataGridView.Columns["TenPhong"].Width = 100;

                    // Ẩn các cột không cần thiết
                    if (dataGridView.Columns.Contains("MaPhim"))
                        dataGridView.Columns["MaPhim"].Visible = false;
                    if (dataGridView.Columns.Contains("MoTa"))
                        dataGridView.Columns["MoTa"].Visible = false;
                    if (dataGridView.Columns.Contains("MaPhong"))
                        dataGridView.Columns["MaPhong"].Visible = false;
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải dữ liệu: " + ex.Message + "\n\nChi tiết: " + ex.InnerException?.Message,
                    "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void dataGridView_CellDoubleClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0 && e.RowIndex < dataGridView.Rows.Count)
            {
                try
                {
                    DataGridViewRow row = dataGridView.Rows[e.RowIndex];

                    // Tạo đối tượng SuatChieuChiTiet từ dòng được chọn
                    SuatChieuChiTiet suatChieu = new SuatChieuChiTiet
                    {
                        MaSuatChieu = Convert.ToInt32(row.Cells["MaSuatChieu"].Value),
                        NgayChieu = Convert.ToDateTime(row.Cells["NgayChieu"].Value),
                        GioBatDau = TimeSpan.Parse(row.Cells["GioBatDau"].Value.ToString()),
                        MaPhim = row.Cells["MaPhim"].Value?.ToString(),
                        TenPhim = row.Cells["TenPhim"].Value?.ToString(),
                        DaoDien = row.Cells["DaoDien"].Value?.ToString(),
                        ThoiLuong = Convert.ToInt32(row.Cells["ThoiLuong"].Value),
                        MoTa = row.Cells["MoTa"].Value?.ToString(),
                        MaPhong = row.Cells["MaPhong"].Value?.ToString(),
                        TenPhong = row.Cells["TenPhong"].Value?.ToString()
                    };

                    // Lấy thông tin nhân viên hiện tại
                    NhanVien currentUser = LoginForm.CurrentUser;

                    if (currentUser == null)
                    {
                        MessageBox.Show("Không tìm thấy thông tin người dùng!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                        return;
                    }

                    // Mở form đặt vé
                    DatVeForm datVeForm = new DatVeForm(suatChieu, currentUser);
                    datVeForm.ShowDialog();

                    // Refresh lại dữ liệu sau khi đóng form đặt vé
                    LoadData();
                }
                catch (Exception ex)
                {
                    MessageBox.Show("Lỗi mở form đặt vé: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
            }
        }

        private void btnRefresh_Click(object sender, EventArgs e)
        {
            LoadData();
        }
    }
}
