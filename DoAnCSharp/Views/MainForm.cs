using System;
using System.Windows.Forms;
using DoAnCSharp.Views.UserControls;

namespace DoAnCSharp.Views
{
    public partial class MainForm : Form
    {
        public MainForm()
        {
            InitializeComponent();
        }

        private void MainForm_Load(object sender, EventArgs e)
        {
            if (LoginForm.CurrentUser != null)
            {
                lblStatusUser.Text = $"Người dùng: {LoginForm.CurrentUser.HoTen} ({LoginForm.CurrentUser.ChucVu})";
            }
            lblStatusTime.Text = $"Thời gian: {DateTime.Now:dd/MM/yyyy HH:mm:ss}";

            // Timer để cập nhật thời gian
            Timer timer = new Timer();
            timer.Interval = 1000;
            timer.Tick += (s, ev) =>
            {
                lblStatusTime.Text = $"Thời gian: {DateTime.Now:dd/MM/yyyy HH:mm:ss}";
            };
            timer.Start();
        }

        private void menuDangXuat_Click(object sender, EventArgs e)
        {
            DialogResult result = MessageBox.Show("Bạn có chắc muốn đăng xuất?",
                "Xác nhận", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                LoginForm.CurrentUser = null;
                this.Close();
                LoginForm loginForm = new LoginForm();
                loginForm.Show();
            }
        }

        private void menuThoat_Click(object sender, EventArgs e)
        {
            DialogResult result = MessageBox.Show("Bạn có chắc muốn thoát?",
                "Xác nhận", MessageBoxButtons.YesNo, MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
            {
                Application.Exit();
            }
        }

        private void LoadUserControl(UserControl control)
        {
            panelContent.Controls.Clear();
            control.Dock = DockStyle.Fill;
            panelContent.Controls.Add(control);
        }

        private void menuQLPhim_Click(object sender, EventArgs e)
        {
            LoadUserControl(new PhimControl());
        }

        private void menuQLSuatChieu_Click(object sender, EventArgs e)
        {
            LoadUserControl(new SuatChieuControl());
        }

        private void menuQLNhanVien_Click(object sender, EventArgs e)
        {
            LoadUserControl(new NhanVienControl());
        }

        private void menuQLKhachHang_Click(object sender, EventArgs e)
        {
            LoadUserControl(new KhachHangControl());
        }

        private void menuDatVe_Click(object sender, EventArgs e)
        {
            LoadUserControl(new DatVeControl());
        }

        private void menuQLHoaDon_Click(object sender, EventArgs e)
        {
            LoadUserControl(new HoaDonControl());
        }

        private void menuThongKeDoanhThu_Click(object sender, EventArgs e)
        {
            LoadUserControl(new ThongKeControl());
        }
    }
}
