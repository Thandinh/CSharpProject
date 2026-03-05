using System;
using System.Collections.Generic;
using System.Drawing;
using System.Linq;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class SuatChieuControl : UserControl
    {
        private SuatChieuService suatChieuService;
        private PhimService phimService;
        private PhongChieuService phongChieuService;
        private bool isEditMode = false;
        private int? selectedMaSuatChieu = null;

        public SuatChieuControl()
        {
            InitializeComponent();
            suatChieuService = new SuatChieuService();
            phimService = new PhimService();
            phongChieuService = new PhongChieuService();
        }

        private void SuatChieuControl_Load(object sender, EventArgs e)
        {
            LoadComboBoxData();
            LoadData();
            ClearInputs();
            SetButtonState(false);
        }

        private void LoadData()
        {
            try
            {
                List<SuatChieuChiTiet> list = suatChieuService.GetAllSuatChieuChiTiet();
                
                if (list == null || list.Count == 0)
                {
                    MessageBox.Show("Chưa có suất chiếu nào trong hệ thống!\nVui lòng thêm suất chiếu mới.", 
                        "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                }
                
                dataGridView.DataSource = list;

                if (dataGridView.Columns.Count > 0)
                {
                    dataGridView.Columns["MaSuatChieu"].HeaderText = "Mã suất chiếu";
                    dataGridView.Columns["NgayChieu"].HeaderText = "Ngày chiếu";
                    dataGridView.Columns["GioBatDau"].HeaderText = "Giờ bắt đầu";
                    dataGridView.Columns["TenPhim"].HeaderText = "Tên phim";
                    dataGridView.Columns["DaoDien"].HeaderText = "Đạo diễn";
                    dataGridView.Columns["ThoiLuong"].HeaderText = "Thời lượng (phút)";
                    dataGridView.Columns["TenPhong"].HeaderText = "Tên phòng";
                    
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

        private void LoadComboBoxData()
        {
            try
            {
                // Load phim
                List<Phim> phimList = phimService.GetAllPhim();
                cboPhim.DataSource = phimList;
                cboPhim.DisplayMember = "TenPhim";
                cboPhim.ValueMember = "MaPhim";

                // Load phòng chiếu
                List<PhongChieu> phongList = phongChieuService.GetAllPhongChieu();
                cboPhongChieu.DataSource = phongList;
                cboPhongChieu.DisplayMember = "TenPhong";
                cboPhongChieu.ValueMember = "MaPhong";
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải dữ liệu combobox: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnNew_Click(object sender, EventArgs e)
        {
            ClearInputs();
            isEditMode = false;
            selectedMaSuatChieu = null;
            SetButtonState(true);
            lblMode.Text = "🆕 Tạo mới";
            lblMode.ForeColor = Color.FromArgb(0, 122, 204);
            txtMaSuatChieu.Focus();
        }

        private void btnAdd_Click(object sender, EventArgs e)
        {
            if (!ValidateInputs()) return;

            try
            {
                DateTime ngayGioChieu = dtpNgayChieu.Value.Date.Add(dtpGioChieu.Value.TimeOfDay);

                SuatChieu suatChieu = new SuatChieu
                {
                    MaSuatChieu = int.TryParse(txtMaSuatChieu.Text.Trim(), out int maSC) ? maSC : 0,
                    MaPhim = cboPhim.SelectedValue.ToString(),
                    MaPhongChieu = cboPhongChieu.SelectedValue.ToString(),
                    NgayChieu = dtpNgayChieu.Value.Date,
                    GioChieu = dtpGioChieu.Value.TimeOfDay
                };

                if (isEditMode)
                {
                    if (suatChieuService.SaveSuatChieu(suatChieu))
                    {
                        MessageBox.Show("Cập nhật suất chiếu thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        isEditMode = false;
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Cập nhật suất chiếu thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                else
                {
                    if (suatChieuService.GetSuatChieuById(suatChieu.MaSuatChieu) != null)
                    {
                        MessageBox.Show("Mã suất chiếu đã tồn tại!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }

                    // Kiểm tra trùng lịch chiếu
                    if (CheckScheduleConflict(suatChieu))
                    {
                        MessageBox.Show("Phòng chiếu đã có lịch vào thời gian này!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }

                    if (suatChieuService.SaveSuatChieu(suatChieu))
                    {
                        MessageBox.Show("Thêm suất chiếu thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Thêm suất chiếu thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private bool CheckScheduleConflict(SuatChieu newSuatChieu)
        {
            try
            {
                List<SuatChieu> existingSuatChieus = suatChieuService.GetAllSuatChieu()
                    .Where(sc => sc.MaPhongChieu == newSuatChieu.MaPhongChieu &&
                                 sc.NgayChieu.Date == newSuatChieu.NgayChieu.Date &&
                                 sc.MaSuatChieu != newSuatChieu.MaSuatChieu)
                    .ToList();

                foreach (var sc in existingSuatChieus)
                {
                    TimeSpan timeDiff = Math.Abs((sc.GioChieu - newSuatChieu.GioChieu).TotalMinutes) < 0 
                        ? TimeSpan.FromMinutes(-(sc.GioChieu - newSuatChieu.GioChieu).TotalMinutes) 
                        : sc.GioChieu - newSuatChieu.GioChieu;
                    
                    if (timeDiff.TotalMinutes < 180) // 3 giờ buffer
                    {
                        return true;
                    }
                }

                return false;
            }
            catch
            {
                return false;
            }
        }

        private void btnEdit_Click(object sender, EventArgs e)
        {
            if (selectedMaSuatChieu == null)
            {
                MessageBox.Show("Vui lòng chọn suất chiếu cần sửa!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            isEditMode = true;
            SetButtonState(true);
            lblMode.Text = "✏️ Sửa: " + selectedMaSuatChieu;
            lblMode.ForeColor = Color.FromArgb(255, 193, 7);
            txtMaSuatChieu.Enabled = false;
            cboPhim.Focus();
        }

        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (selectedMaSuatChieu == null)
            {
                MessageBox.Show("Vui lòng chọn suất chiếu cần xóa!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            DialogResult result = MessageBox.Show($"Bạn có chắc muốn xóa suất chiếu '{txtMaSuatChieu.Text}'?",
                "Xác nhận xóa", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                try
                {
                    if (suatChieuService.DeleteSuatChieu(selectedMaSuatChieu.Value))
                    {
                        MessageBox.Show("Xóa suất chiếu thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        selectedMaSuatChieu = null;
                    }
                    else
                    {
                        MessageBox.Show("Xóa suất chiếu thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                catch (Exception ex)
                {
                    MessageBox.Show("Lỗi: " + ex.Message + "\nSuất chiếu có thể đã có vé đặt!",
                        "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
            }
        }

        private void btnRefresh_Click(object sender, EventArgs e)
        {
            LoadData();
            ClearInputs();
            SetButtonState(false);
            isEditMode = false;
            selectedMaSuatChieu = null;
            lblMode.Text = "";
        }

        private void dataGridView_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dataGridView.Rows[e.RowIndex];
                selectedMaSuatChieu = Convert.ToInt32(row.Cells["MaSuatChieu"].Value);

                // Load dữ liệu từ SuatChieuChiTiet
                txtMaSuatChieu.Text = selectedMaSuatChieu.ToString();
                cboPhim.SelectedValue = row.Cells["MaPhim"].Value?.ToString();
                cboPhongChieu.SelectedValue = row.Cells["MaPhong"].Value?.ToString();
                dtpNgayChieu.Value = Convert.ToDateTime(row.Cells["NgayChieu"].Value);
                
                // Xử lý GioBatDau - convert từ TimeSpan sang DateTime
                TimeSpan gioBatDau = TimeSpan.Parse(row.Cells["GioBatDau"].Value.ToString());
                dtpGioChieu.Value = DateTime.Today.Add(gioBatDau);

                SetButtonState(false);
                txtMaSuatChieu.Enabled = true;
            }
        }

        private void ClearInputs()
        {
            txtMaSuatChieu.Clear();
            if (cboPhim.Items.Count > 0) cboPhim.SelectedIndex = 0;
            if (cboPhongChieu.Items.Count > 0) cboPhongChieu.SelectedIndex = 0;
            dtpNgayChieu.Value = DateTime.Now;
            dtpGioChieu.Value = DateTime.Now;
            selectedMaSuatChieu = null;
            txtMaSuatChieu.Enabled = true;
        }

        private void SetButtonState(bool isEditing)
        {
            btnNew.Enabled = !isEditing;
            btnAdd.Enabled = isEditing;
            btnEdit.Enabled = !isEditing && selectedMaSuatChieu != null;
            btnDelete.Enabled = !isEditing && selectedMaSuatChieu != null;
            btnRefresh.Enabled = !isEditing;
        }

        private bool ValidateInputs()
        {
            if (string.IsNullOrWhiteSpace(txtMaSuatChieu.Text))
            {
                MessageBox.Show("Vui lòng nhập mã suất chiếu!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtMaSuatChieu.Focus();
                return false;
            }

            if (cboPhim.SelectedValue == null)
            {
                MessageBox.Show("Vui lòng chọn phim!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                cboPhim.Focus();
                return false;
            }

            if (cboPhongChieu.SelectedValue == null)
            {
                MessageBox.Show("Vui lòng chọn phòng chiếu!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                cboPhongChieu.Focus();
                return false;
            }

            DateTime ngayGioChieu = dtpNgayChieu.Value.Date.Add(dtpGioChieu.Value.TimeOfDay);
            if (ngayGioChieu < DateTime.Now && !isEditMode)
            {
                MessageBox.Show("Ngày giờ chiếu không thể trong quá khứ!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                dtpNgayChieu.Focus();
                return false;
            }

            return true;
        }
    }
}
