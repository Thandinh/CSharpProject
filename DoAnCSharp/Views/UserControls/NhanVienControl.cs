using System;
using System.Collections.Generic;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class NhanVienControl : UserControl
    {
        private NhanVienService nhanVienService;
        private bool isEditMode = false;
        private string selectedMaNV = null;

        public NhanVienControl()
        {
            InitializeComponent();
            nhanVienService = new NhanVienService();
        }

        private void NhanVienControl_Load(object sender, EventArgs e)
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
                List<NhanVien> list = nhanVienService.GetAllNhanVien();
                dataGridView.DataSource = list;

                if (dataGridView.Columns.Count > 0)
                {
                    dataGridView.Columns["MaNV"].HeaderText = "Mã NV";
                    dataGridView.Columns["HoTen"].HeaderText = "Họ tên";
                    dataGridView.Columns["GioiTinhText"].HeaderText = "Giới tính";
                    dataGridView.Columns["NgaySinh"].HeaderText = "Ngày sinh";
                    dataGridView.Columns["SoDT"].HeaderText = "Số điện thoại";
                    dataGridView.Columns["ChucVu"].HeaderText = "Chức vụ";
                    dataGridView.Columns["DiaChi"].HeaderText = "Địa chỉ";
                    dataGridView.Columns["TenTK"].HeaderText = "Tên TK";
                    dataGridView.Columns["TinhTrangText"].HeaderText = "Tình trạng";

                    // Ẩn các cột không cần thiết và trùng
                    dataGridView.Columns["GioiTinh"].Visible = false;
                    dataGridView.Columns["MatKhau"].Visible = false;
                    dataGridView.Columns["TinhTrang"].Visible = false;
                    dataGridView.Columns["MaNhanVien"].Visible = false;
                    dataGridView.Columns["Sdt"].Visible = false;
                    dataGridView.Columns["TenTaiKhoan"].Visible = false;
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải dữ liệu: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void LoadComboBoxData()
        {
            cboGioiTinh.Items.Clear();
            cboGioiTinh.Items.Add("Nam");
            cboGioiTinh.Items.Add("Nữ");
            cboGioiTinh.SelectedIndex = 0;

            cboChucVu.Items.Clear();
            cboChucVu.Items.Add("Quản lý");
            cboChucVu.Items.Add("Nhân viên");
            cboChucVu.SelectedIndex = 1;

            cboTinhTrang.Items.Clear();
            cboTinhTrang.Items.Add("Đang làm việc");
            cboTinhTrang.Items.Add("Đã nghỉ việc");
            cboTinhTrang.SelectedIndex = 0;
        }

        private void btnNew_Click(object sender, EventArgs e)
        {
            ClearInputs();
            isEditMode = false;
            selectedMaNV = null;
            SetButtonState(true);
            txtMaNV.Focus();
            lblMode.Text = "🆕 Tạo mới";
            lblMode.ForeColor = System.Drawing.Color.FromArgb(0, 122, 204);
        }

        private void btnAdd_Click(object sender, EventArgs e)
        {
            if (!ValidateInputs()) return;

            try
            {
                NhanVien nhanVien = new NhanVien
                {
                    MaNV = txtMaNV.Text.Trim(),
                    HoTen = txtHoTen.Text.Trim(),
                    GioiTinh = cboGioiTinh.SelectedIndex == 0, // 0=Nam (true), 1=Nữ (false)
                    NgaySinh = dtpNgaySinh.Value,
                    SoDT = txtSoDT.Text.Trim(),
                    ChucVu = cboChucVu.SelectedItem.ToString(),
                    DiaChi = txtDiaChi.Text.Trim(),
                    TenTK = txtTenTK.Text.Trim(),
                    MatKhau = txtMatKhau.Text.Trim(),
                    TinhTrang = cboTinhTrang.SelectedIndex == 0 // 0=Đang làm (true), 1=Nghỉ việc (false)
                };

                if (isEditMode)
                {
                    if (nhanVienService.SaveNhanVien(nhanVien))
                    {
                        MessageBox.Show("Cập nhật nhân viên thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        isEditMode = false;
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Cập nhật nhân viên thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                else
                {
                    if (nhanVienService.GetNhanVienById(nhanVien.MaNV) != null)
                    {
                        MessageBox.Show("Mã nhân viên đã tồn tại!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }

                    if (nhanVienService.SaveNhanVien(nhanVien))
                    {
                        MessageBox.Show("Thêm nhân viên thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Thêm nhân viên thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnEdit_Click(object sender, EventArgs e)
        {
            if (selectedMaNV == null)
            {
                MessageBox.Show("Vui lòng chọn nhân viên cần sửa!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            isEditMode = true;
            SetButtonState(true);
            lblMode.Text = "✏️ Sửa: " + selectedMaNV;
            lblMode.ForeColor = System.Drawing.Color.FromArgb(255, 193, 7);
            txtMaNV.Enabled = false;
            txtHoTen.Focus();
        }

        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (selectedMaNV == null)
            {
                MessageBox.Show("Vui lòng chọn nhân viên cần xóa!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            DialogResult result = MessageBox.Show($"Bạn có chắc muốn xóa nhân viên '{txtHoTen.Text}'?",
                "Xác nhận xóa", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                try
                {
                    if (nhanVienService.DeleteNhanVien(selectedMaNV))
                    {
                        MessageBox.Show("Xóa nhân viên thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        selectedMaNV = null;
                    }
                    else
                    {
                        MessageBox.Show("Xóa nhân viên thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                catch (Exception ex)
                {
                    MessageBox.Show("Lỗi: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
            }
        }

        private void btnRefresh_Click(object sender, EventArgs e)
        {
            LoadData();
            ClearInputs();
            SetButtonState(false);
            isEditMode = false;
            selectedMaNV = null;
            lblMode.Text = "";
        }

        private void dataGridView_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dataGridView.Rows[e.RowIndex];
                selectedMaNV = row.Cells["MaNV"].Value.ToString();

                txtMaNV.Text = selectedMaNV;
                txtHoTen.Text = row.Cells["HoTen"].Value.ToString();
                cboGioiTinh.SelectedIndex = (bool)row.Cells["GioiTinh"].Value ? 0 : 1;
                dtpNgaySinh.Value = Convert.ToDateTime(row.Cells["NgaySinh"].Value);
                txtSoDT.Text = row.Cells["SoDT"].Value.ToString();
                string chucVu = row.Cells["ChucVu"].Value?.ToString() ?? "Nhân viên";
                cboChucVu.SelectedIndex = chucVu == "Quản lý" ? 0 : 1;
                txtDiaChi.Text = row.Cells["DiaChi"].Value.ToString();
                txtTenTK.Text = row.Cells["TenTK"].Value.ToString();
                txtMatKhau.Text = row.Cells["MatKhau"].Value.ToString();
                cboTinhTrang.SelectedIndex = (bool)row.Cells["TinhTrang"].Value ? 0 : 1;

                SetButtonState(false);
                txtMaNV.Enabled = true;
            }
        }

        private void ClearInputs()
        {
            txtMaNV.Clear();
            txtHoTen.Clear();
            cboGioiTinh.SelectedIndex = 0;
            dtpNgaySinh.Value = DateTime.Now.AddYears(-20);
            txtSoDT.Clear();
            cboChucVu.SelectedIndex = 1;
            txtDiaChi.Clear();
            txtTenTK.Clear();
            txtMatKhau.Clear();
            cboTinhTrang.SelectedIndex = 0;
            selectedMaNV = null;
            txtMaNV.Enabled = true;
        }

        private void SetButtonState(bool isEditing)
        {
            btnNew.Enabled = !isEditing;
            btnAdd.Enabled = isEditing;
            btnEdit.Enabled = !isEditing && selectedMaNV != null;
            btnDelete.Enabled = !isEditing && selectedMaNV != null;
            btnRefresh.Enabled = !isEditing;
        }

        private bool ValidateInputs()
        {
            if (string.IsNullOrWhiteSpace(txtMaNV.Text))
            {
                MessageBox.Show("Vui lòng nhập mã nhân viên!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtMaNV.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtHoTen.Text))
            {
                MessageBox.Show("Vui lòng nhập họ tên!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtHoTen.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtSoDT.Text))
            {
                MessageBox.Show("Vui lòng nhập số điện thoại!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSoDT.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtTenTK.Text))
            {
                MessageBox.Show("Vui lòng nhập tên tài khoản!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtTenTK.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtMatKhau.Text))
            {
                MessageBox.Show("Vui lòng nhập mật khẩu!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtMatKhau.Focus();
                return false;
            }

            return true;
        }
    }
}
