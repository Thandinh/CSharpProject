using System;
using System.Collections.Generic;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class KhachHangControl : UserControl
    {
        private KhachHangService khachHangService;
        private bool isEditMode = false;
        private string selectedSdt = null;

        public KhachHangControl()
        {
            InitializeComponent();
            khachHangService = new KhachHangService();
        }

        private void KhachHangControl_Load(object sender, EventArgs e)
        {
            LoadData();
            cboGioiTinh.SelectedIndex = 0;
            ClearInputs();
            SetButtonState(false);
        }

        private void LoadData()
        {
            try
            {
                List<KhachHang> list = khachHangService.GetAllKhachHang();
                dataGridView.DataSource = list;

                // Tùy chỉnh hiển thị cột
                if (dataGridView.Columns.Count > 0)
                {
                    dataGridView.Columns["Sdt"].HeaderText = "Số điện thoại";
                    dataGridView.Columns["HoTen"].HeaderText = "Họ tên";
                    dataGridView.Columns["GioiTinh"].HeaderText = "Giới tính";
                    dataGridView.Columns["DiaChi"].HeaderText = "Địa chỉ";
                    dataGridView.Columns["NgaySinh"].HeaderText = "Ngày sinh";
                    
                    // Ẩn cột GioiTinhText nếu có
                    if (dataGridView.Columns.Contains("GioiTinhText"))
                        dataGridView.Columns["GioiTinhText"].Visible = false;
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải dữ liệu: " + ex.Message,
                    "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnNew_Click(object sender, EventArgs e)
        {
            ClearInputs();
            isEditMode = false;
            selectedSdt = null;
            SetButtonState(true);
            txtSdt.Focus();
            lblMode.Text = "🆕 Tạo mới";
            lblMode.ForeColor = System.Drawing.Color.FromArgb(0, 122, 204);
        }

        private void btnAdd_Click(object sender, EventArgs e)
        {
            if (!ValidateInputs())
                return;

            try
            {
                KhachHang kh = new KhachHang
                {
                    Sdt = txtSdt.Text.Trim(),
                    HoTen = txtHoTen.Text.Trim(),
                    GioiTinh = cboGioiTinh.SelectedIndex == 0,
                    DiaChi = txtDiaChi.Text.Trim(),
                    NgaySinh = dtpNgaySinh.Value
                };

                if (isEditMode)
                {
                    // Cập nhật
                    if (khachHangService.SaveKhachHang(kh))
                    {
                        MessageBox.Show("Cập nhật khách hàng thành công!",
                            "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        isEditMode = false;
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Cập nhật khách hàng thất bại!",
                            "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                else
                {
                    // Kiểm tra trùng số điện thoại
                    if (khachHangService.GetKhachHangBySdt(kh.Sdt) != null)
                    {
                        MessageBox.Show("Số điện thoại đã tồn tại!",
                            "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }

                    // Thêm mới
                    if (khachHangService.SaveKhachHang(kh))
                    {
                        MessageBox.Show("Thêm khách hàng thành công!",
                            "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Thêm khách hàng thất bại!",
                            "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi: " + ex.Message,
                    "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnEdit_Click(object sender, EventArgs e)
        {
            if (selectedSdt == null)
            {
                MessageBox.Show("Vui lòng chọn khách hàng cần sửa!",
                    "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            isEditMode = true;
            SetButtonState(true);
            txtSdt.Enabled = false; // Không cho sửa số điện thoại (primary key)
            txtHoTen.Focus();
            lblMode.Text = "✏️ Sửa: " + selectedSdt;
            lblMode.ForeColor = System.Drawing.Color.FromArgb(255, 193, 7);
        }

        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (selectedSdt == null)
            {
                MessageBox.Show("Vui lòng chọn khách hàng cần xóa!",
                    "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            DialogResult result = MessageBox.Show(
                $"Bạn có chắc muốn xóa khách hàng '{txtHoTen.Text}'?",
                "Xác nhận xóa", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                try
                {
                    if (khachHangService.DeleteKhachHang(selectedSdt))
                    {
                        MessageBox.Show("Xóa khách hàng thành công!",
                            "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        selectedSdt = null;
                    }
                    else
                    {
                        MessageBox.Show("Xóa khách hàng thất bại!",
                            "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                catch (Exception ex)
                {
                    MessageBox.Show("Lỗi: " + ex.Message + "\nKhách hàng có thể đã có dữ liệu liên quan!",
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
            selectedSdt = null;
            lblMode.Text = "";
        }

        private void dataGridView_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dataGridView.Rows[e.RowIndex];
                selectedSdt = row.Cells["Sdt"].Value.ToString();

                txtSdt.Text = selectedSdt;
                txtHoTen.Text = row.Cells["HoTen"].Value.ToString();
                txtDiaChi.Text = row.Cells["DiaChi"].Value.ToString();
                cboGioiTinh.SelectedIndex = Convert.ToBoolean(row.Cells["GioiTinh"].Value) ? 0 : 1;
                dtpNgaySinh.Value = Convert.ToDateTime(row.Cells["NgaySinh"].Value);

                SetButtonState(false);
                txtSdt.Enabled = true;
            }
        }

        private void ClearInputs()
        {
            txtSdt.Clear();
            txtHoTen.Clear();
            txtDiaChi.Clear();
            cboGioiTinh.SelectedIndex = 0;
            dtpNgaySinh.Value = DateTime.Now;
            selectedSdt = null;
            txtSdt.Enabled = true;
        }

        private void SetButtonState(bool isEditing)
        {
            btnNew.Enabled = !isEditing;
            btnAdd.Enabled = isEditing;
            btnEdit.Enabled = !isEditing && selectedSdt != null;
            btnDelete.Enabled = !isEditing && selectedSdt != null;
            btnRefresh.Enabled = !isEditing;
        }

        private bool ValidateInputs()
        {
            if (string.IsNullOrWhiteSpace(txtSdt.Text))
            {
                MessageBox.Show("Vui lòng nhập số điện thoại!",
                    "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSdt.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtHoTen.Text))
            {
                MessageBox.Show("Vui lòng nhập họ tên!",
                    "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtHoTen.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtDiaChi.Text))
            {
                MessageBox.Show("Vui lòng nhập địa chỉ!",
                    "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtDiaChi.Focus();
                return false;
            }

            if (dtpNgaySinh.Value > DateTime.Now)
            {
                MessageBox.Show("Ngày sinh không hợp lệ!",
                    "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                dtpNgaySinh.Focus();
                return false;
            }

            return true;
        }
    }
}
