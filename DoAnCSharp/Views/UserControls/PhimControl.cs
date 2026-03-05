using System;
using System.Collections.Generic;
using System.Drawing;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views.UserControls
{
    public partial class PhimControl : UserControl
    {
        private PhimService phimService;
        private bool isEditMode = false;
        private string selectedMaPhim = null;

        public PhimControl()
        {
            InitializeComponent();
            phimService = new PhimService();
        }

        private void PhimControl_Load(object sender, EventArgs e)
        {
            LoadData();
            ClearInputs();
            SetButtonState(false);
        }

        private void LoadData()
        {
            try
            {
                List<Phim> list = phimService.GetAllPhim();
                dataGridView.DataSource = list;

                if (dataGridView.Columns.Count > 0)
                {
                    dataGridView.Columns["MaPhim"].HeaderText = "Mã phim";
                    dataGridView.Columns["TenPhim"].HeaderText = "Tên phim";
                    dataGridView.Columns["TheLoai"].HeaderText = "Thể loại";
                    dataGridView.Columns["DaoDien"].HeaderText = "Đạo diễn";
                    dataGridView.Columns["QuocGia"].HeaderText = "Quốc gia";
                    dataGridView.Columns["NamPhatHanh"].HeaderText = "Năm";
                    dataGridView.Columns["ThoiLuong"].HeaderText = "Thời lượng (phút)";
                    dataGridView.Columns["MoTa"].HeaderText = "Mô tả";
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải dữ liệu: " + ex.Message, "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void btnNew_Click(object sender, EventArgs e)
        {
            ClearInputs();
            isEditMode = false;
            selectedMaPhim = null;
            SetButtonState(true);
            lblMode.Text = "🆕 Tạo mới";
            lblMode.ForeColor = Color.FromArgb(0, 122, 204);
            txtMaPhim.Focus();
        }

        private void btnAdd_Click(object sender, EventArgs e)
        {
            if (!ValidateInputs()) return;

            try
            {
                Phim phim = new Phim
                {
                    MaPhim = txtMaPhim.Text.Trim(),
                    TenPhim = txtTenPhim.Text.Trim(),
                    TheLoai = txtTheLoai.Text.Trim(),
                    DaoDien = txtDaoDien.Text.Trim(),
                    QuocGia = txtQuocGia.Text.Trim(),
                    NamPhatHanh = (int)nudNamPhatHanh.Value,
                    ThoiLuong = (int)nudThoiLuong.Value,
                    MoTa = txtMoTa.Text.Trim()
                };

                if (isEditMode)
                {
                    if (phimService.SavePhim(phim))
                    {
                        MessageBox.Show("Cập nhật phim thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        isEditMode = false;
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Cập nhật phim thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                else
                {
                    if (phimService.GetPhimById(phim.MaPhim) != null)
                    {
                        MessageBox.Show("Mã phim đã tồn tại!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                        return;
                    }

                    if (phimService.SavePhim(phim))
                    {
                        MessageBox.Show("Thêm phim thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        lblMode.Text = "";
                    }
                    else
                    {
                        MessageBox.Show("Thêm phim thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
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
            if (selectedMaPhim == null)
            {
                MessageBox.Show("Vui lòng chọn phim cần sửa!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            isEditMode = true;
            SetButtonState(true);
            lblMode.Text = "✏️ Sửa: " + selectedMaPhim;
            lblMode.ForeColor = Color.FromArgb(255, 193, 7);
            txtMaPhim.Enabled = false;
            txtTenPhim.Focus();
        }

        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (selectedMaPhim == null)
            {
                MessageBox.Show("Vui lòng chọn phim cần xóa!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            DialogResult result = MessageBox.Show($"Bạn có chắc muốn xóa phim '{txtTenPhim.Text}'?",
                "Xác nhận xóa", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                try
                {
                    if (phimService.DeletePhim(selectedMaPhim))
                    {
                        MessageBox.Show("Xóa phim thành công!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                        LoadData();
                        ClearInputs();
                        SetButtonState(false);
                        selectedMaPhim = null;
                    }
                    else
                    {
                        MessageBox.Show("Xóa phim thất bại!", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    }
                }
                catch (Exception ex)
                {
                    MessageBox.Show("Lỗi: " + ex.Message + "\nPhim có thể đang được sử dụng trong suất chiếu!",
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
            selectedMaPhim = null;
            lblMode.Text = "";
        }

        private void dataGridView_CellClick(object sender, DataGridViewCellEventArgs e)
        {
            if (e.RowIndex >= 0)
            {
                DataGridViewRow row = dataGridView.Rows[e.RowIndex];
                selectedMaPhim = row.Cells["MaPhim"].Value.ToString();

                txtMaPhim.Text = selectedMaPhim;
                txtTenPhim.Text = row.Cells["TenPhim"].Value.ToString();
                txtTheLoai.Text = row.Cells["TheLoai"].Value.ToString();
                txtDaoDien.Text = row.Cells["DaoDien"].Value.ToString();
                txtQuocGia.Text = row.Cells["QuocGia"].Value.ToString();
                nudNamPhatHanh.Value = Convert.ToInt32(row.Cells["NamPhatHanh"].Value);
                nudThoiLuong.Value = Convert.ToInt32(row.Cells["ThoiLuong"].Value);
                txtMoTa.Text = row.Cells["MoTa"].Value.ToString();

                SetButtonState(false);
                txtMaPhim.Enabled = true;
            }
        }

        private void ClearInputs()
        {
            txtMaPhim.Clear();
            txtTenPhim.Clear();
            txtTheLoai.Clear();
            txtDaoDien.Clear();
            txtQuocGia.Clear();
            nudNamPhatHanh.Value = DateTime.Now.Year;
            nudThoiLuong.Value = 90;
            txtMoTa.Clear();
            selectedMaPhim = null;
            txtMaPhim.Enabled = true;
        }

        private void SetButtonState(bool isEditing)
        {
            btnNew.Enabled = !isEditing;
            btnAdd.Enabled = isEditing;
            btnEdit.Enabled = !isEditing && selectedMaPhim != null;
            btnDelete.Enabled = !isEditing && selectedMaPhim != null;
            btnRefresh.Enabled = !isEditing;
        }

        private bool ValidateInputs()
        {
            if (string.IsNullOrWhiteSpace(txtMaPhim.Text))
            {
                MessageBox.Show("Vui lòng nhập mã phim!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtMaPhim.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtTenPhim.Text))
            {
                MessageBox.Show("Vui lòng nhập tên phim!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtTenPhim.Focus();
                return false;
            }

            if (string.IsNullOrWhiteSpace(txtTheLoai.Text))
            {
                MessageBox.Show("Vui lòng nhập thể loại!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtTheLoai.Focus();
                return false;
            }

            if (nudThoiLuong.Value <= 0)
            {
                MessageBox.Show("Thời lượng phải lớn hơn 0!", "Cảnh báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                nudThoiLuong.Focus();
                return false;
            }

            return true;
        }
    }
}
