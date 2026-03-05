using System;
using System.Collections.Generic;
using System.Drawing;
using System.Linq;
using System.Windows.Forms;
using DoAnCSharp.BLL;
using DoAnCSharp.Models;

namespace DoAnCSharp.Views
{
    public partial class DatVeForm : Form
    {
        private Button[,] seatButtons;
        private SuatChieuChiTiet suatChieu;
        private NhanVien nhanVien;
        private List<Button> selectedSeats = new List<Button>();
        
        private KhachHangService khachHangService;
        private DatVeService datVeService;
        private ChiTietDatVeService chiTietDatVeService;

        public DatVeForm(SuatChieuChiTiet sc, NhanVien nv)
        {
            InitializeComponent();
            this.suatChieu = sc;
            this.nhanVien = nv;
            
            khachHangService = new KhachHangService();
            datVeService = new DatVeService();
            chiTietDatVeService = new ChiTietDatVeService();
            
            LoadMovieInfo();
            CreateSeatButtons();
        }

        private void LoadMovieInfo()
        {
            lblTenPhim.Text = suatChieu.TenPhim;
            lblDaoDien.Text = suatChieu.DaoDien;
            lblThoiLuong.Text = suatChieu.ThoiLuong + " Phút";
            lblNgayChieu.Text = suatChieu.NgayChieu.ToString("dd/MM/yyyy");
            lblGioChieu.Text = suatChieu.GioBatDau.ToString(@"hh\:mm");
            lblTenPhong.Text = suatChieu.TenPhong;
        }

        private void CreateSeatButtons()
        {
            seatButtons = new Button[6, 6];
            string[] rows = { "A", "B", "C", "D", "E", "F" };
            Color[] rowColors = {
                Color.FromArgb(255, 218, 185),  // Hàng A
                Color.FromArgb(189, 183, 107),  // Hàng B
                Color.FromArgb(221, 160, 221),  // Hàng C
                Color.FromArgb(144, 238, 144),  // Hàng D
                Color.FromArgb(143, 188, 143),  // Hàng E
                Color.FromArgb(176, 196, 222)   // Hàng F
            };
            int[] prices = { 25000, 30000, 35000, 40000, 50000, 45000 };

            panelSeats.Controls.Clear();
            panelSeats.AutoScroll = false;
            
            int buttonWidth = 70;
            int buttonHeight = 50;
            int spacing = 5;
            int startX = 20;
            int startY = 20;

            for (int i = 0; i < 6; i++)
            {
                for (int j = 0; j < 6; j++)
                {
                    Button btn = new Button();
                    btn.Size = new Size(buttonWidth, buttonHeight);
                    btn.Location = new Point(
                        startX + j * (buttonWidth + spacing),
                        startY + i * (buttonHeight + spacing)
                    );
                    btn.Text = rows[i] + (j + 1);
                    btn.BackColor = rowColors[i];
                    btn.ForeColor = Color.Black;
                    btn.Font = new Font("Arial", 10, FontStyle.Bold);
                    btn.Tag = new { Row = i, Col = j, Price = prices[i], Color = rowColors[i] };
                    btn.Click += SeatButton_Click;
                    
                    ToolTip tooltip = new ToolTip();
                    tooltip.SetToolTip(btn, $"Giá {prices[i]:N0} đ");
                    
                    seatButtons[i, j] = btn;
                    panelSeats.Controls.Add(btn);
                }
            }
            
            // Load ghế đã đặt
            LoadBookedSeats();
        }

        private void LoadBookedSeats()
        {
            try
            {
                // Lấy danh sách chi tiết đặt vé cho suất chiếu này
                List<ChiTietDatVe> bookedSeats = chiTietDatVeService.GetBySuatChieu(suatChieu.MaSuatChieu);
                
                foreach (var seat in bookedSeats)
                {
                    // seat.MaGhe có định dạng "A1", "B2", etc.
                    if (!string.IsNullOrEmpty(seat.MaGhe) && seat.MaGhe.Length >= 2)
                    {
                        char rowChar = seat.MaGhe[0];
                        string colStr = seat.MaGhe.Substring(1);
                        
                        int row = rowChar - 'A';  // A=0, B=1, ...
                        if (int.TryParse(colStr, out int col))
                        {
                            col = col - 1;  // Chuyển từ 1-based sang 0-based
                            
                            if (row >= 0 && row < 6 && col >= 0 && col < 6)
                            {
                                Button btn = seatButtons[row, col];
                                btn.BackColor = Color.Red;
                                btn.ForeColor = Color.White;
                                btn.Enabled = false;  // Không cho phép click vào ghế đã đặt
                            }
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi tải ghế đã đặt: " + ex.Message, "Lỗi", 
                    MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void SeatButton_Click(object sender, EventArgs e)
        {
            Button btn = sender as Button;
            if (btn == null) return;

            dynamic tag = btn.Tag;
            
            if (btn.BackColor == Color.Red)
            {
                MessageBox.Show("Ghế này đã được đặt!", "Thông báo", 
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (btn.BackColor == Color.Blue)
            {
                // Bỏ chọn
                btn.BackColor = tag.Color;
                btn.ForeColor = Color.Black;
                selectedSeats.Remove(btn);
            }
            else
            {
                // Chọn ghế
                btn.BackColor = Color.Blue;
                btn.ForeColor = Color.White;
                selectedSeats.Add(btn);
            }

            UpdateTotalPrice();
        }

        private void UpdateTotalPrice()
        {
            decimal total = 0;
            List<string> seatNames = new List<string>();
            
            foreach (Button btn in selectedSeats)
            {
                dynamic tag = btn.Tag;
                total += tag.Price;
                seatNames.Add(btn.Text);
            }

            lblTongTien.Text = total.ToString("N0") + " đ";
            lblGheDaChon.Text = seatNames.Count > 0 ? string.Join(", ", seatNames) : "";
        }

        private void btnThanhToan_Click(object sender, EventArgs e)
        {
            if (selectedSeats.Count == 0)
            {
                MessageBox.Show("Vui lòng chọn ghế!", "Thông báo", 
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            if (string.IsNullOrWhiteSpace(txtHoTen.Text))
            {
                MessageBox.Show("Vui lòng nhập họ tên!", "Thông báo", 
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtHoTen.Focus();
                return;
            }

            if (string.IsNullOrWhiteSpace(txtSDT.Text))
            {
                MessageBox.Show("Vui lòng nhập số điện thoại!", "Thông báo", 
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSDT.Focus();
                return;
            }

            DialogResult result = MessageBox.Show("Bạn có chắc chắn muốn bán vé?", 
                "Xác nhận", MessageBoxButtons.YesNo, MessageBoxIcon.Question);
            
            if (result == DialogResult.Yes)
            {
                ThanhToan();
            }
        }

        private void ThanhToan()
        {
            try
            {
                // 1. Lưu/cập nhật thông tin khách hàng
                KhachHang kh = new KhachHang
                {
                    Sdt = txtSDT.Text.Trim(),
                    HoTen = txtHoTen.Text.Trim(),
                    GioiTinh = rdNam.Checked,
                    NgaySinh = dtpNgaySinh.Value,
                    DiaChi = txtDiaChi.Text.Trim()
                };
                
                khachHangService.SaveKhachHang(kh);

                // 2. Tạo đặt vé
                DatVe datVe = new DatVe
                {
                    MaNhanVien = nhanVien.MaNhanVien,
                    MaKhachHang = txtSDT.Text.Trim(),
                    MaSuatChieu = suatChieu.MaSuatChieu,
                    NgayDat = DateTime.Now,
                    GioDat = DateTime.Now.TimeOfDay,
                    TongTien = selectedSeats.Sum(btn => (decimal)((dynamic)btn.Tag).Price)
                };

                int maDatVe = datVeService.CreateDatVe(datVe);

                if (maDatVe > 0)
                {
                    // 3. Lưu chi tiết đặt vé
                    foreach (Button btn in selectedSeats)
                    {
                        dynamic tag = btn.Tag;
                        ChiTietDatVe chiTiet = new ChiTietDatVe
                        {
                            MaDatVe = maDatVe,
                            MaGhe = btn.Text,
                            MaPhong = suatChieu.MaPhong,
                            GiaVe = tag.Price
                        };
                        chiTietDatVeService.AddChiTietDatVe(chiTiet);
                        
                        // Đánh dấu ghế đã đặt
                        btn.BackColor = Color.Red;
                        btn.ForeColor = Color.White;
                        btn.Enabled = false;
                    }

                    selectedSeats.Clear();
                    UpdateTotalPrice();

                    MessageBox.Show($"Đặt vé thành công!\nMã hóa đơn: {maDatVe}", 
                        "Thành công", MessageBoxButtons.OK, MessageBoxIcon.Information);
                    
                    ClearCustomerInfo();
                }
                else
                {
                    MessageBox.Show("Đặt vé thất bại!", "Lỗi", 
                        MessageBoxButtons.OK, MessageBoxIcon.Error);
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi: " + ex.Message, "Lỗi", 
                    MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void ClearCustomerInfo()
        {
            txtHoTen.Clear();
            txtSDT.Clear();
            txtDiaChi.Clear();
            rdNam.Checked = true;
            dtpNgaySinh.Value = DateTime.Now.AddYears(-20);
        }
    }
}
